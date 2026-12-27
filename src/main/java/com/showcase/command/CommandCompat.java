package com.showcase.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

#if MC_VER >= 2641
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestionProviders;
#else
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
#endif

import java.util.concurrent.CompletableFuture;

public final class CommandCompat {
    private CommandCompat() {
    }

    public static ArgumentType<String> word() {
#if MC_VER >= 2641
        return StringArgument.word();
#else
        return StringArgumentType.word();
#endif
    }

    public static ArgumentType<String> string() {
#if MC_VER >= 2641
        return StringArgument.string();
#else
        return StringArgumentType.string();
#endif
    }

    public static ArgumentType<String> greedyString() {
#if MC_VER >= 2641
        return StringArgument.greedyString();
#else
        return StringArgumentType.greedyString();
#endif
    }

    public static String getString(CommandContext<?> context, String name) {
#if MC_VER >= 2641
        return StringArgument.getString(context, name);
#else
        return StringArgumentType.getString(context, name);
#endif
    }

    public static ArgumentType<Integer> integer(int min) {
#if MC_VER >= 2641
        return IntegerArgument.integer(min);
#else
        return IntegerArgumentType.integer(min);
#endif
    }

    public static ArgumentType<Integer> integer(int min, int max) {
#if MC_VER >= 2641
        return IntegerArgument.integer(min, max);
#else
        return IntegerArgumentType.integer(min, max);
#endif
    }

    public static int getInteger(CommandContext<?> context, String name) {
#if MC_VER >= 2641
        return IntegerArgument.getInteger(context, name);
#else
        return IntegerArgumentType.getInteger(context, name);
#endif
    }

    public static SuggestionProvider<CommandSourceStack> serverSuggestions(ServerSuggestionProvider provider) {
#if MC_VER >= 2641
        return SuggestionProviders.serverOnly((server, context, builder) ->
                provider.suggest(server, context.getSource().entity() instanceof ServerPlayer player ? player : null, builder));
#else
        return (context, builder) -> provider.suggest(
                context.getSource().getServer(), context.getSource().getPlayer(), builder);
#endif
    }

    @FunctionalInterface
    public interface ServerSuggestionProvider {
        CompletableFuture<Suggestions> suggest(MinecraftServer server, @Nullable ServerPlayer player, SuggestionsBuilder builder);
    }
}
