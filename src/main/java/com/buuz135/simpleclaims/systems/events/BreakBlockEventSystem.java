package com.buuz135.simpleclaims.systems.events;

import com.buuz135.simpleclaims.claim.ChristmasIsland;
import com.buuz135.simpleclaims.claim.ClaimManager;

import com.buuz135.simpleclaims.util.ClaimActorResolver;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.entity.entities.ProjectileComponent;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.modules.projectile.config.StandardPhysicsProvider;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Set;


public class BreakBlockEventSystem extends EntityEventSystem<EntityStore, BreakBlockEvent> {

    public BreakBlockEventSystem() {
        super(BreakBlockEvent.class);
    }

    @Override
    public void handle(final int index, @Nonnull final ArchetypeChunk<EntityStore> archetypeChunk, @Nonnull final Store<EntityStore> store, @Nonnull final CommandBuffer<EntityStore> commandBuffer, @Nonnull final BreakBlockEvent event) {
        // TODO: This class will be used later to implement https://github.com/Buuz135/SimpleClaims/issues/52
        // For now, this fixes the issue of SimpleClaims not blocking breaks at all in Creative Mode.
        Ref<EntityStore> ref = archetypeChunk.getReferenceTo(index);
        var world = store.getExternalData().getWorld();
        if (world != null && ChristmasIsland.matches(world.getName())) {
            var actor = archetypeChunk.getComponent(index, PlayerRef.getComponentType());
            boolean staff = actor != null && ClaimManager.getInstance().getAdminClaimOverrides().contains(actor.getUuid());
            if (!ChristmasIsland.canMine(event.getBlockType().getId(), actor != null, staff)) event.setCancelled(true);
            return;
        }
        // The extra NPC/projectile query terms below apply only to Christmas Island.
        if (archetypeChunk.getComponent(index, PlayerRef.getComponentType()) == null
                && archetypeChunk.getComponent(index, StandardPhysicsProvider.getComponentType()) == null
                && archetypeChunk.getComponent(index, ProjectileComponent.getComponentType()) == null) return;
        var playerUuid = ClaimActorResolver.resolvePlayerUuid(ref, store);
        if (!ClaimActorResolver.isBlockBreakAllowed(playerUuid, world != null ? world.getName() : null, event.getTargetBlock().x(), event.getTargetBlock().z(), event.getBlockType().getId())) {
            event.setCancelled(true);
        }
    }

    @Nullable
    @Override
    public Query<EntityStore> getQuery() {
        return Query.or(
            com.hypixel.hytale.server.npc.components.NPCComponent.getComponentType(),
            com.hypixel.hytale.server.core.modules.projectile.component.Projectile.getComponentType(),
            PlayerRef.getComponentType(),
            StandardPhysicsProvider.getComponentType(),
            ProjectileComponent.getComponentType()
        );
    }

    @NonNullDecl
    @Override
    public Set<Dependency<EntityStore>> getDependencies() {
        return Collections.singleton(RootDependency.first());
    }
}
