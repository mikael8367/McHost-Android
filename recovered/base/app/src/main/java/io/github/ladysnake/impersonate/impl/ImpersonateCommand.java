package io.github.ladysnake.impersonate.impl;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.github.ladysnake.impersonate.Impersonator;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import me.lucko.fabric.api.permissions.v0.Permissions;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2186;
import net.minecraft.class_2191;
import net.minecraft.class_2232;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/ImpersonateCommand.class */
public final class ImpersonateCommand {
    public static final class_2960 DEFAULT_IMPERSONATION_KEY;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ImpersonateCommand.class.desiredAssertionStatus();
        DEFAULT_IMPERSONATION_KEY = new class_2960("impersonate:command");
    }

    public static void register(CommandDispatcher<class_2168> dispatcher) {
        dispatcher.register(class_2170.method_9247("impersonate").requires(Permissions.require("impersonate.command.disguise.query.self", 2)).then(class_2170.method_9247("disguise").then(class_2170.method_9247("as").requires(Permissions.require("impersonate.command.disguise.self", 2)).then(class_2170.method_9244("disguise", class_2191.method_9329()).executes(context -> {
            return startImpersonation((class_2168) context.getSource(), class_2191.method_9330(context, "disguise"), Collections.singleton(((class_2168) context.getSource()).method_44023()), DEFAULT_IMPERSONATION_KEY);
        }).then(class_2170.method_9244("targets", class_2186.method_9308()).requires(Permissions.require("impersonate.command.disguise", 2)).executes(context2 -> {
            return startImpersonation((class_2168) context2.getSource(), class_2191.method_9330(context2, "disguise"), class_2186.method_9312(context2, "targets"), DEFAULT_IMPERSONATION_KEY);
        }).then(class_2170.method_9244("key", class_2232.method_9441()).executes(context3 -> {
            return startImpersonation((class_2168) context3.getSource(), class_2191.method_9330(context3, "disguise"), class_2186.method_9312(context3, "targets"), class_2232.method_9443(context3, "key"));
        }))))).then(class_2170.method_9247("clear").requires(Permissions.require("impersonate.command.disguise.self", 2)).executes(context4 -> {
            return stopImpersonation((class_2168) context4.getSource(), Collections.singleton(((class_2168) context4.getSource()).method_44023()), null);
        }).then(class_2170.method_9244("targets", class_2186.method_9308()).requires(Permissions.require("impersonate.command.disguise", 2)).executes(context5 -> {
            return stopImpersonation((class_2168) context5.getSource(), class_2186.method_9312(context5, "targets"), null);
        }).then(class_2170.method_9244("key", class_2232.method_9441()).executes(context6 -> {
            return stopImpersonation((class_2168) context6.getSource(), class_2186.method_9312(context6, "targets"), class_2232.method_9443(context6, "key"));
        })))).then(class_2170.method_9247("query").requires(Permissions.require("impersonate.command.disguise.query.self", 2)).executes(context7 -> {
            return queryImpersonation((class_2168) context7.getSource(), ((class_2168) context7.getSource()).method_44023(), null);
        }).then(class_2170.method_9244("target", class_2186.method_9305()).requires(Permissions.require("impersonate.command.disguise.query", 2)).executes(context8 -> {
            return queryImpersonation((class_2168) context8.getSource(), class_2186.method_9315(context8, "target"), null);
        }).then(class_2170.method_9244("key", class_2232.method_9441()).executes(context9 -> {
            return queryImpersonation((class_2168) context9.getSource(), class_2186.method_9315(context9, "target"), class_2232.method_9443(context9, "key"));
        }))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int queryImpersonation(class_2168 source, class_3222 player, @Nullable class_2960 key) {
        GameProfile profile;
        String str;
        String name;
        if (key == null) {
            profile = Impersonator.get(player).getImpersonatedProfile();
        } else {
            profile = Impersonator.get(player).getImpersonatedProfile(key);
        }
        if (profile == null) {
            str = "query.no_one";
        } else {
            str = "query";
        }
        if (profile == null) {
            name = "";
        } else {
            name = profile.getName();
        }
        sendImpersonationFeedback(source, player, str, name);
        return profile == null ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int stopImpersonation(class_2168 source, Collection<class_3222> players, @Nullable class_2960 key) {
        GameProfile impersonated;
        int count = 0;
        for (class_3222 player : players) {
            Impersonator impersonator = Impersonator.get(player);
            if (key == null) {
                impersonated = impersonator.getImpersonatedProfile();
                impersonator.stopImpersonations();
            } else {
                impersonated = impersonator.stopImpersonation(key);
            }
            if (impersonated != null) {
                sendImpersonationFeedback(source, player, "clear", impersonated.getName());
                count++;
            }
        }
        return count;
    }

    private static void sendImpersonationFeedback(class_2168 source, class_3222 player, String command, Object arg) {
        if (source.method_9228() == player) {
            source.method_9226(() -> {
                return class_2561.method_43469("impersonate:commands.disguise." + command + ".success.self", new Object[]{arg});
            }, true);
        } else {
            source.method_9226(() -> {
                return class_2561.method_43469("impersonate:commands.disguise." + command + ".success.other", new Object[]{player.method_5476(), arg});
            }, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mojang.brigadier.exceptions.CommandSyntaxException */
    public static int startImpersonation(class_2168 source, Collection<GameProfile> profiles, Collection<class_3222> players, class_2960 impersonationKey) throws CommandSyntaxException {
        if (!$assertionsDisabled && profiles.isEmpty()) {
            throw new AssertionError();
        }
        Iterator<GameProfile> it = profiles.iterator();
        GameProfile disguise = it.next();
        if (it.hasNext()) {
            throw class_2186.field_9864.create();
        }
        int count = 0;
        stopImpersonation(source, players, impersonationKey);
        for (class_3222 player : players) {
            Impersonator.get(player).impersonate(impersonationKey, disguise);
            sendImpersonationFeedback(source, player, "start", disguise.getName());
            count++;
        }
        return count;
    }
}
