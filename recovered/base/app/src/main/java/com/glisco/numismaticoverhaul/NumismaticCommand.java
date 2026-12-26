package com.glisco.numismaticoverhaul;

import com.glisco.numismaticoverhaul.currency.Currency;
import com.glisco.numismaticoverhaul.currency.CurrencyComponent;
import com.glisco.numismaticoverhaul.currency.CurrencyConverter;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.onyxstudios.cca.internal.base.AbstractComponentContainer;
import io.wispforest.owo.offline.OfflineDataLookup;
import io.wispforest.owo.ops.TextOps;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_124;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2186;
import net.minecraft.class_3222;
import net.minecraft.class_3324;
import net.minecraft.class_7157;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticCommand.class */
public class NumismaticCommand {
    public static void register(CommandDispatcher<class_2168> dispatcher, class_7157 registryAccess, class_2170.class_5364 environment) {
        dispatcher.register(class_2170.method_9247("numismatic").then(class_2170.method_9247("balance").requires(serverCommandSource -> {
            return serverCommandSource.method_9259(2);
        }).then(class_2170.method_9244("player", class_2186.method_9308()).then(class_2170.method_9247("get").executes(NumismaticCommand::get)).then(longSubcommand("set", "value", NumismaticCommand::set)).then(longSubcommand("add", "amount", modify(1L))).then(longSubcommand("subtract", "amount", modify(-1L))))).then(class_2170.method_9247("serverworth").executes(NumismaticCommand::serverWorth)));
    }

    private static LiteralArgumentBuilder<class_2168> longSubcommand(String name, String argName, Command<class_2168> command) {
        return class_2170.method_9247(name).then(class_2170.method_9244(argName, LongArgumentType.longArg(0L)).executes(command));
    }

    private static int serverWorth(CommandContext<class_2168> context) {
        class_3324 playerManager = ((class_2168) context.getSource()).method_9211().method_3760();
        List<UUID> onlineUUIDs = playerManager.method_14571().stream().map((v0) -> {
            return v0.method_5667();
        }).toList();
        List<UUID> offlineUUIDs = OfflineDataLookup.savedPlayers().stream().filter(uuid -> {
            return !onlineUUIDs.contains(uuid);
        }).toList();
        long serverWorth = 0;
        for (UUID onlineId : onlineUUIDs) {
            serverWorth += ((CurrencyComponent) ModComponents.CURRENCY.get(playerManager.method_14602(onlineId))).getValue();
        }
        for (UUID offlineId : offlineUUIDs) {
            serverWorth += OfflineDataLookup.get(offlineId).method_10562(AbstractComponentContainer.NBT_KEY).method_10562("numismatic-overhaul:currency").method_10537("Value");
        }
        long finalServerWorth = serverWorth;
        ((class_2168) context.getSource()).method_9226(() -> {
            return TextOps.withColor("numismatic §> server net worth: " + finalServerWorth, new int[]{Currency.GOLD.getNameColor(), TextOps.color(class_124.field_1080)});
        }, false);
        return (int) serverWorth;
    }

    private static int set(CommandContext<class_2168> context) throws CommandSyntaxException {
        long value = LongArgumentType.getLong(context, "value");
        Collection<class_3222> players = class_2186.method_9312(context, "player");
        for (class_3222 player : players) {
            ((CurrencyComponent) ModComponents.CURRENCY.get(player)).setValue(value);
            ((class_2168) context.getSource()).method_9226(() -> {
                return TextOps.withColor("numismatic §> balance of " + player.method_5820() + " set to: " + value, new int[]{Currency.GOLD.getNameColor(), TextOps.color(class_124.field_1080)});
            }, false);
        }
        return CurrencyConverter.asInt(value);
    }

    private static int get(CommandContext<class_2168> context) throws CommandSyntaxException {
        Collection<class_3222> players = class_2186.method_9312(context, "player");
        long totalBalance = 0;
        for (class_3222 player : players) {
            long balance = ((CurrencyComponent) ModComponents.CURRENCY.get(player)).getValue();
            totalBalance += balance;
            ((class_2168) context.getSource()).method_9226(() -> {
                return TextOps.withColor("numismatic §> balance of " + player.method_5820() + ": " + balance, new int[]{Currency.GOLD.getNameColor(), TextOps.color(class_124.field_1080)});
            }, false);
        }
        return CurrencyConverter.asInt(totalBalance);
    }

    private static Command<class_2168> modify(long multiplier) {
        return context -> {
            long amount = LongArgumentType.getLong(context, "amount");
            Collection<class_3222> players = class_2186.method_9312(context, "player");
            long lastValue = 0;
            for (class_3222 player : players) {
                CurrencyComponent currencyComponent = (CurrencyComponent) ModComponents.CURRENCY.get(player);
                currencyComponent.silentModify(amount * multiplier);
                lastValue = currencyComponent.getValue();
                ((class_2168) context.getSource()).method_9226(() -> {
                    return TextOps.withColor("numismatic §> balance of " + player.method_5820() + " set to: " + currencyComponent.getValue(), new int[]{Currency.GOLD.getNameColor(), TextOps.color(class_124.field_1080)});
                }, false);
            }
            return CurrencyConverter.asInt(lastValue);
        };
    }
}
