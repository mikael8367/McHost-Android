package eu.midnightdust.lib.config;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import eu.midnightdust.lib.util.PlatformFunctions;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2561;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/AutoCommand.class */
public class AutoCommand {
    public static List<LiteralArgumentBuilder<class_2168>> commands = new ArrayList();
    private LiteralArgumentBuilder<class_2168> command;
    final Field entry;
    final String modid;

    public AutoCommand(Field entry, String modid) {
        this.entry = entry;
        this.modid = modid;
    }

    public void register() {
        this.command = class_2170.method_9247(this.modid);
        command();
        LiteralArgumentBuilder<class_2168> finalized = class_2170.method_9247("midnightconfig").requires(source -> {
            return source.method_9259(2);
        }).then(this.command);
        PlatformFunctions.registerCommand(finalized);
        commands.add(finalized);
    }

    private void command() {
        if (this.entry.getType() == Integer.TYPE) {
            this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx -> {
                return getValue((class_2168) ctx.getSource());
            }).then(class_2170.method_9244("value", IntegerArgumentType.integer((int) ((MidnightConfig.Entry) this.entry.getAnnotation(MidnightConfig.Entry.class)).min(), (int) ((MidnightConfig.Entry) this.entry.getAnnotation(MidnightConfig.Entry.class)).max())).executes(ctx2 -> {
                return setValue((class_2168) ctx2.getSource(), Integer.valueOf(IntegerArgumentType.getInteger(ctx2, "value")));
            })));
            return;
        }
        if (this.entry.getType() == Double.TYPE) {
            this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx3 -> {
                return getValue((class_2168) ctx3.getSource());
            }).then(class_2170.method_9244("value", DoubleArgumentType.doubleArg(((MidnightConfig.Entry) this.entry.getAnnotation(MidnightConfig.Entry.class)).min(), ((MidnightConfig.Entry) this.entry.getAnnotation(MidnightConfig.Entry.class)).max())).executes(ctx4 -> {
                return setValue((class_2168) ctx4.getSource(), Double.valueOf(DoubleArgumentType.getDouble(ctx4, "value")));
            })));
            return;
        }
        if (this.entry.getType() == Boolean.TYPE) {
            this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx5 -> {
                return getValue((class_2168) ctx5.getSource());
            }).then(class_2170.method_9247(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE).executes(ctx6 -> {
                return setValue((class_2168) ctx6.getSource(), true);
            })));
            this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx7 -> {
                return getValue((class_2168) ctx7.getSource());
            }).then(class_2170.method_9247("false").executes(ctx8 -> {
                return setValue((class_2168) ctx8.getSource(), false);
            })));
        } else {
            if (this.entry.getType().isEnum()) {
                for (int i4 = 0; i4 < this.entry.getType().getEnumConstants().length; i4++) {
                    Object enumValue = Arrays.stream(this.entry.getType().getEnumConstants()).toList().get(i4);
                    this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx9 -> {
                        return getValue((class_2168) ctx9.getSource());
                    }).then(class_2170.method_9247(enumValue.toString()).executes(ctx10 -> {
                        return setValue((class_2168) ctx10.getSource(), enumValue);
                    })));
                }
                return;
            }
            this.command = this.command.then(class_2170.method_9247(this.entry.getName()).executes(ctx11 -> {
                return getValue((class_2168) ctx11.getSource());
            }).then(class_2170.method_9244("value", StringArgumentType.string()).executes(ctx12 -> {
                return setValue((class_2168) ctx12.getSource(), StringArgumentType.getString(ctx12, "value"));
            })));
        }
    }

    private int setValue(class_2168 source, Object value) {
        try {
            this.entry.set(null, value);
            MidnightConfig.write(this.modid);
            source.method_9226(() -> {
                return class_2561.method_43470("Successfully set " + this.entry.getName() + " to " + value);
            }, true);
            return 1;
        } catch (Exception e10) {
            source.method_9213(class_2561.method_43470("Could not set " + this.entry.getName() + " to value " + value + ": " + e10));
            return 0;
        }
    }

    private int getValue(class_2168 source) {
        source.method_9226(() -> {
            try {
                return class_2561.method_43470("The value of " + this.entry.getName() + " is " + this.entry.get(null));
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            }
        }, false);
        return 0;
    }
}
