package net.soulsweaponry.events;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Called at the end of every {@link LivingEntity} tick, on both sides.
 * See {@link net.soulsweaponry.mixin.LivingEntityMixin}.
 */
public interface LivingEntityTickCallback {

    List<LivingEntityTickCallback> LISTENERS = new CopyOnWriteArrayList<>();

    static void register(LivingEntityTickCallback listener) {
        LISTENERS.add(listener);
    }

    static ActionResult invoke(LivingEntity entity) {
        for (LivingEntityTickCallback listener : LISTENERS) {
            ActionResult result = listener.tick(entity);
            if (result != ActionResult.PASS) {
                return result;
            }
        }
        return ActionResult.PASS;
    }

    ActionResult tick(LivingEntity entity);
}
