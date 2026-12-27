package com.showcase.utils.permissions;

import com.showcase.ShowcaseMod;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;

import java.util.function.Predicate;

#if MC_VER >= 2641
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
#endif

public class PermissionChecker {
    public static boolean hasPermission(CommandSourceStack ctx, String permission, int fallbackLevel) {
        return ctx.checkPermission(permissionId(permission), PermissionLevel.byId(fallbackLevel));
    }

    public static boolean hasPermission(ServerPlayer player, String permission, int fallbackLevel) {
        return player.checkPermission(permissionId(permission), PermissionLevel.byId(fallbackLevel));
    }

    public static boolean isOp(CommandSourceStack ctx) {
        return hasPermission(ctx, com.showcase.utils.permissions.Permissions.ADMIN, 4);
    }

    public static boolean isOp(ServerPlayer player) {
        return hasPermission(player, com.showcase.utils.permissions.Permissions.ADMIN, 4);
    }

    public static Predicate<CommandSourceStack> require(String permission, int fallbackLevel) {
#if MC_VER >= 2641
        return PermissionPredicates.require(permissionId(permission), PermissionLevel.byId(fallbackLevel));
#else
        return source -> hasPermission(source, permission, fallbackLevel);
#endif
    }

    public static Predicate<CommandSourceStack> requireOp() {
#if MC_VER >= 2641
        return PermissionPredicates.require(
                permissionId(com.showcase.utils.permissions.Permissions.ADMIN), PermissionLevel.byId(4));
#else
        return PermissionChecker::isOp;
#endif
    }

    public static Predicate<CommandSourceStack> requirePlayer(String permission, int fallbackLevel) {
#if MC_VER >= 2641
        return PermissionPredicates.<CommandSourceStack>custom(context -> {
            CommandSourceStack source = context.get(PermissionContext.COMMAND_SOURCE_STACK);
            return source != null && source.isPlayer() && hasPermission(source, permission, fallbackLevel);
        }, false);
#else
        return source -> source.isPlayer() && hasPermission(source, permission, fallbackLevel);
#endif
    }
    
    private static Identifier permissionId(String permission) {
        return Identifier.fromNamespaceAndPath(ShowcaseMod.MOD_ID.toLowerCase(), permission.replace('.', '/'));
    }
}
