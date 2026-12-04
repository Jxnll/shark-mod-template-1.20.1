
package com.jenell.sharkmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;
import net.minecraft.util.math.MathHelper;

public class SharkEntity extends WaterCreatureEntity implements GeoEntity {

    private final AnimatableInstanceCache cache =
            GeckoLibUtil.createInstanceCache(this);

    public SharkEntity(EntityType<? extends SharkEntity> entityType, World world) {
        super(entityType, world);

        this.moveControl = new AquaticMoveControl(
                this, 85, 20, 7F, 1.0F, false
        );
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.getWorld().isClient && this.isTouchingWater()) {

            if (this.getTarget() instanceof PlayerEntity player
                    && !player.isTouchingWater()) {

                // Se acerca horizontalmente al jugador
                double dx = player.getX() - this.getX();
                double dz = player.getZ() - this.getZ();

                double distance = Math.sqrt(dx * dx + dz * dz);

                if (distance > 0.1) {
                    dx /= distance;
                    dz /= distance;
                }

                // Altura a la que intenta llegar
                double targetY = player.getY() - 1.2;

                double dy = MathHelper.clamp(
                        (targetY - this.getY()) * 0.08,
                        -0.04,
                        0.08
                );

                this.getNavigation().stop();

                this.setVelocity(
                        dx * 0.12,
                        dy,
                        dz * 0.12
                );
            }
        }
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        SwimNavigation navigation = new SwimNavigation(this, world);
        navigation.setCanSwim(true);
        return navigation;
    }

    @Override
    protected void initGoals() {

        // Ataca jugadores
        this.goalSelector.add(1,
                new MeleeAttackGoal(this, 7.0, true));

        // Nada por su cuenta
        this.goalSelector.add(2,
                new SwimAroundGoal(this, 1.0, 10));

        // Mira alrededor
        this.goalSelector.add(3,
                new LookAroundGoal(this));

        // Busca jugadores
        this.targetSelector.add(1,
                new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void registerControllers(
            AnimatableManager.ControllerRegistrar controllers) {

        controllers.add(new AnimationController<>(
                this,
                "controller",
                0,
                state -> state.setAndContinue(
                        RawAnimation.begin()
                                .thenLoop("animation.sharkk")
                )
        ));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
