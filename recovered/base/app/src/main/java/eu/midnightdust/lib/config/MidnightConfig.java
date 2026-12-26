package eu.midnightdust.lib.config;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.UnityAdsConstants;
import eu.midnightdust.lib.util.PlatformFunctions;
import java.awt.Color;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1074;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_342;
import net.minecraft.class_357;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_4265;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import net.minecraft.class_5481;
import net.minecraft.class_6379;
import net.minecraft.class_7919;
import net.minecraft.class_8086;
import net.minecraft.class_8087;
import net.minecraft.class_8088;
import net.minecraft.class_8089;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig.class */
public abstract class MidnightConfig {
    private static Path path;
    private static final Pattern INTEGER_ONLY = Pattern.compile("(-?[0-9]*)");
    private static final Pattern DECIMAL_ONLY = Pattern.compile("-?([\\d]+\\.?[\\d]*|[\\d]*\\.?[\\d]+|\\.)");
    private static final Pattern HEXADECIMAL_ONLY = Pattern.compile("(-?[#0-9a-fA-F]*)");
    private static final List<EntryInfo> entries = new ArrayList();
    public static final Map<String, Class<?>> configClass = new HashMap();
    private static final Gson gson = new GsonBuilder().excludeFieldsWithModifiers(new int[]{128}).excludeFieldsWithModifiers(new int[]{2}).addSerializationExclusionStrategy(new HiddenAnnotationExclusionStrategy()).setPrettyPrinting().create();

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$Client.class */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Client {
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$Comment.class */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Comment {
        boolean centered() default false;

        String category() default "default";
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$Entry.class */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Entry {
        int width() default 100;

        double min() default Double.MIN_NORMAL;

        double max() default Double.MAX_VALUE;

        String name() default "";

        boolean isColor() default false;

        boolean isSlider() default false;

        int precision() default 100;

        String category() default "default";
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$Hidden.class */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Hidden {
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$Server.class */
    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Server {
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$EntryInfo.class */
    protected static class EntryInfo {
        Field field;
        Object widget;
        int width;
        boolean centered;
        class_2561 error;
        Object defaultValue;
        Object value;
        String tempValue;
        boolean inLimits = true;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        String f21239id;
        class_2561 name;
        int index;
        class_339 colorButton;
        class_8087 tab;

        protected EntryInfo() {
        }
    }

    public static void init(String modid, Class<?> config) {
        path = PlatformFunctions.getConfigDirectory().resolve(modid + ".json");
        configClass.put(modid, config);
        for (Field field : config.getFields()) {
            EntryInfo info = new EntryInfo();
            if ((field.isAnnotationPresent(Entry.class) || field.isAnnotationPresent(Comment.class)) && !field.isAnnotationPresent(Server.class) && !field.isAnnotationPresent(Hidden.class) && PlatformFunctions.isClientEnv()) {
                initClient(modid, field, info);
            }
            if (field.isAnnotationPresent(Comment.class)) {
                info.centered = ((Comment) field.getAnnotation(Comment.class)).centered();
            }
            if (field.isAnnotationPresent(Entry.class)) {
                try {
                    info.defaultValue = field.get(null);
                } catch (IllegalAccessException e10) {
                }
            }
        }
        try {
            gson.fromJson(Files.newBufferedReader(path), config);
        } catch (Exception e11) {
            write(modid);
        }
        for (EntryInfo info2 : entries) {
            if (info2.field.isAnnotationPresent(Entry.class)) {
                try {
                    info2.value = info2.field.get(null);
                    info2.tempValue = info2.value.toString();
                } catch (IllegalAccessException e12) {
                }
            }
        }
    }

    @Environment(EnvType.CLIENT)
    private static void initClient(String modid, Field field, EntryInfo info) {
        Class<?> type = field.getType();
        Entry e10 = (Entry) field.getAnnotation(Entry.class);
        info.width = e10 != null ? e10.width() : 0;
        info.field = field;
        info.f21239id = modid;
        if (e10 != null) {
            if (!e10.name().equals("")) {
                info.name = class_2561.method_43471(e10.name());
            }
            if (type == Integer.TYPE) {
                textField(info, Integer::parseInt, INTEGER_ONLY, (int) e10.min(), (int) e10.max(), true);
            } else if (type == Float.TYPE) {
                textField(info, Float::parseFloat, DECIMAL_ONLY, (float) e10.min(), (float) e10.max(), false);
            } else if (type == Double.TYPE) {
                textField(info, Double::parseDouble, DECIMAL_ONLY, e10.min(), e10.max(), false);
            } else if (type == String.class || type == List.class) {
                textField(info, (v0) -> {
                    return v0.length();
                }, null, Math.min(e10.min(), 0.0d), Math.max(e10.max(), 1.0d), true);
            } else if (type == Boolean.TYPE) {
                Function<Object, class_2561> func = value -> {
                    return class_2561.method_43471(((Boolean) value).booleanValue() ? "gui.yes" : "gui.no").method_27692(((Boolean) value).booleanValue() ? class_124.field_1060 : class_124.field_1061);
                };
                info.widget = new AbstractMap.SimpleEntry(button -> {
                    info.value = Boolean.valueOf(!((Boolean) info.value).booleanValue());
                    button.method_25355((class_2561) func.apply(info.value));
                }, func);
            } else if (type.isEnum()) {
                List<?> values = Arrays.asList(field.getType().getEnumConstants());
                Function<Object, class_2561> func2 = value2 -> {
                    return class_2561.method_43471(modid + ".midnightconfig.enum." + type.getSimpleName() + "." + info.value.toString());
                };
                info.widget = new AbstractMap.SimpleEntry(button2 -> {
                    int index = values.indexOf(info.value) + 1;
                    info.value = values.get(index >= values.size() ? 0 : index);
                    button2.method_25355((class_2561) func2.apply(info.value));
                }, func2);
            }
        }
        entries.add(info);
    }

    public static class_7919 getTooltip(EntryInfo info) {
        class_2561 class_2561VarMethod_43471;
        if (info.error != null) {
            class_2561VarMethod_43471 = info.error;
        } else {
            class_2561VarMethod_43471 = class_1074.method_4663(info.f21239id + ".midnightconfig." + info.field.getName() + ".tooltip") ? class_2561.method_43471(info.f21239id + ".midnightconfig." + info.field.getName() + ".tooltip") : class_2561.method_43473();
        }
        return class_7919.method_47407(class_2561VarMethod_43471);
    }

    private static void textField(EntryInfo info, Function<String, Number> f10, Pattern pattern, double min, double max, boolean cast) {
        boolean isNumber = pattern != null;
        info.widget = (t10, b10) -> {
            return s3 -> {
                String str;
                class_2561 class_2561VarMethod_27692;
                String s3 = s3.trim();
                if (!s3.isEmpty() && isNumber && !pattern.matcher(s3).matches()) {
                    return false;
                }
                Number value = 0;
                boolean inLimits = false;
                info.error = null;
                if ((!isNumber || !s3.isEmpty()) && !s3.equals("-") && !s3.equals(".")) {
                    try {
                        value = (Number) f10.apply(s3);
                        inLimits = value.doubleValue() >= min && value.doubleValue() <= max;
                        if (inLimits) {
                            class_2561VarMethod_27692 = null;
                        } else {
                            if (value.doubleValue() < min) {
                                str = "§cMinimum " + (isNumber ? "value" : "length") + (cast ? " is " + ((int) min) : " is " + min);
                            } else {
                                str = "§cMaximum " + (isNumber ? "value" : "length") + (cast ? " is " + ((int) max) : " is " + max);
                            }
                            class_2561VarMethod_27692 = class_2561.method_43470(str).method_27692(class_124.field_1061);
                        }
                        info.error = class_2561VarMethod_27692;
                        t10.method_47400(getTooltip(info));
                    } catch (NumberFormatException e10) {
                        return false;
                    }
                }
                info.tempValue = s3;
                t10.method_1868(inLimits ? -1 : -34953);
                info.inLimits = inLimits;
                b10.field_22763 = entries.stream().allMatch(e11 -> {
                    return e11.inLimits;
                });
                if (inLimits && info.field.getType() != List.class) {
                    info.value = isNumber ? value : s3;
                } else if (inLimits) {
                    if (((List) info.value).size() == info.index) {
                        ((List) info.value).add("");
                    }
                    ((List) info.value).set(info.index, (String) Arrays.stream(info.tempValue.replace("[", "").replace("]", "").split(", ")).toList().get(0));
                }
                if (((Entry) info.field.getAnnotation(Entry.class)).isColor()) {
                    if (!s3.contains("#")) {
                        s3 = "#" + s3;
                    }
                    if (!HEXADECIMAL_ONLY.matcher(s3).matches()) {
                        return false;
                    }
                    try {
                        info.colorButton.method_25355(class_2561.method_43470("⬛").method_10862(class_2583.field_24360.method_36139(Color.decode(info.tempValue).getRGB())));
                        return true;
                    } catch (Exception e12) {
                        return true;
                    }
                }
                return true;
            };
        };
    }

    public static void write(String modid) {
        path = PlatformFunctions.getConfigDirectory().resolve(modid + ".json");
        try {
            if (!Files.exists(path, new LinkOption[0])) {
                Files.createFile(path, new FileAttribute[0]);
            }
            Files.write(path, gson.toJson(configClass.get(modid).getDeclaredConstructor(new Class[0]).newInstance(new Object[0])).getBytes(), new OpenOption[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Environment(EnvType.CLIENT)
    public static class_437 getScreen(class_437 parent, String modid) {
        return new MidnightConfigScreen(parent, modid);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$MidnightConfigScreen.class */
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigScreen extends class_437 {
        public final String translationPrefix;
        public final class_437 parent;
        public final String modid;
        public MidnightConfigListWidget list;
        public boolean reload;
        public class_8088 tabManager;
        public Map<String, class_8087> tabs;
        public class_8087 prevTab;
        public class_8089 tabNavigation;
        public class_4185 done;
        public double scrollProgress;

        protected MidnightConfigScreen(class_437 parent, String modid) {
            super(class_2561.method_43471(modid + ".midnightconfig.title"));
            this.reload = false;
            this.tabManager = new class_8088(a10 -> {
            }, a11 -> {
            });
            this.tabs = new HashMap();
            this.scrollProgress = 0.0d;
            this.parent = parent;
            this.modid = modid;
            this.translationPrefix = modid + ".midnightconfig.";
            loadValues();
            for (EntryInfo e10 : MidnightConfig.entries) {
                if (e10.f21239id.equals(modid)) {
                    String tabId = e10.field.isAnnotationPresent(Entry.class) ? ((Entry) e10.field.getAnnotation(Entry.class)).category() : ((Comment) e10.field.getAnnotation(Comment.class)).category();
                    String name = this.translationPrefix + "category." + tabId;
                    if (!class_1074.method_4663(name) && tabId.equals(BuildConfig.FLAVOR)) {
                        name = this.translationPrefix + "title";
                    }
                    if (this.tabs.containsKey(name)) {
                        e10.tab = this.tabs.get(name);
                    } else {
                        class_8087 tab = new class_8086(class_2561.method_43471(name));
                        e10.tab = tab;
                        this.tabs.put(name, tab);
                    }
                }
            }
            this.tabNavigation = class_8089.method_48623(this.tabManager, this.field_22789).method_48631((class_8087[]) this.tabs.values().toArray(new class_8087[0])).method_48627();
            this.tabNavigation.method_48987(0, false);
            this.tabNavigation.method_49613();
            this.prevTab = this.tabManager.method_48614();
        }

        public void method_25393() {
            super.method_25393();
            if (this.prevTab != null && this.prevTab != this.tabManager.method_48614()) {
                this.prevTab = this.tabManager.method_48614();
                this.list.clear();
                fillList();
                this.list.method_25307(0.0d);
            }
            this.scrollProgress = this.list.method_25341();
            for (EntryInfo info : MidnightConfig.entries) {
                try {
                    info.field.set(null, info.value);
                } catch (IllegalAccessException e10) {
                }
            }
            updateResetButtons();
        }

        public void updateResetButtons() {
            if (this.list != null) {
                for (ButtonEntry entry : this.list.method_25396()) {
                    if (entry.buttons != null && entry.buttons.size() > 1) {
                        class_4185 class_4185Var = entry.buttons.get(1);
                        if (class_4185Var instanceof class_4185) {
                            class_4185 button = class_4185Var;
                            button.field_22763 = !Objects.equals(entry.info.value.toString(), entry.info.defaultValue.toString());
                        }
                    }
                }
            }
        }

        public void loadValues() {
            try {
                MidnightConfig.gson.fromJson(Files.newBufferedReader(MidnightConfig.path), MidnightConfig.configClass.get(this.modid));
            } catch (Exception e10) {
                MidnightConfig.write(this.modid);
            }
            for (EntryInfo info : MidnightConfig.entries) {
                if (info.field.isAnnotationPresent(Entry.class)) {
                    try {
                        info.value = info.field.get(null);
                        info.tempValue = info.value.toString();
                    } catch (IllegalAccessException e11) {
                    }
                }
            }
        }

        public boolean method_25404(int keyCode, int scanCode, int modifiers) {
            if (this.tabNavigation.method_48988(keyCode)) {
                return true;
            }
            return super.method_25404(keyCode, scanCode, modifiers);
        }

        public void method_25426() {
            super.method_25426();
            this.tabNavigation.method_48618(this.field_22789);
            this.tabNavigation.method_49613();
            if (this.tabs.size() > 1) {
                method_37063(this.tabNavigation);
            }
            method_37063(class_4185.method_46430(class_5244.field_24335, button -> {
                loadValues();
                ((class_310) Objects.requireNonNull(this.field_22787)).method_1507(this.parent);
            }).method_46434((this.field_22789 / 2) - 154, this.field_22790 - 28, 150, 20).method_46431());
            this.done = method_37063(class_4185.method_46430(class_5244.field_24334, button2 -> {
                for (EntryInfo info : MidnightConfig.entries) {
                    if (info.f21239id.equals(this.modid)) {
                        try {
                            info.field.set(null, info.value);
                        } catch (IllegalAccessException e10) {
                        }
                    }
                }
                MidnightConfig.write(this.modid);
                ((class_310) Objects.requireNonNull(this.field_22787)).method_1507(this.parent);
            }).method_46434((this.field_22789 / 2) + 4, this.field_22790 - 28, 150, 20).method_46431());
            this.list = new MidnightConfigListWidget(this.field_22787, this.field_22789, this.field_22790, 32, this.field_22790 - 32, 25);
            if (this.field_22787 != null && this.field_22787.field_1687 != null) {
                this.list.method_31322(false);
            }
            method_25429(this.list);
            fillList();
            this.reload = true;
        }

        public void fillList() {
            MidnightSliderWidget class_342Var;
            for (EntryInfo info : MidnightConfig.entries) {
                if (info.f21239id.equals(this.modid) && (info.tab == null || info.tab == this.tabManager.method_48614())) {
                    class_2561 name = (class_2561) Objects.requireNonNullElseGet(info.name, () -> {
                        return class_2561.method_43471(this.translationPrefix + info.field.getName());
                    });
                    class_4185 resetButton = class_4185.method_46430(class_2561.method_43470("Reset").method_27692(class_124.field_1061), button -> {
                        info.value = info.defaultValue;
                        info.tempValue = info.defaultValue.toString();
                        info.index = 0;
                        this.list.clear();
                        fillList();
                    }).method_46434(this.field_22789 - 205, 0, 40, 20).method_46431();
                    if (info.widget instanceof Map.Entry) {
                        Map.Entry<class_4185.class_4241, Function<Object, class_2561>> widget = (Map.Entry) info.widget;
                        if (info.field.getType().isEnum()) {
                            widget.setValue(value -> {
                                return class_2561.method_43471(this.translationPrefix + "enum." + info.field.getType().getSimpleName() + "." + info.value.toString());
                            });
                        }
                        this.list.addButton(List.of(class_4185.method_46430(widget.getValue().apply(info.value), widget.getKey()).method_46434(this.field_22789 - 160, 0, 150, 20).method_46436(MidnightConfig.getTooltip(info)).method_46431(), resetButton), name, info);
                    } else if (info.field.getType() == List.class) {
                        if (!this.reload) {
                            info.index = 0;
                        }
                        class_342 widget2 = new class_342(this.field_22793, this.field_22789 - 160, 0, 150, 20, class_2561.method_43473());
                        widget2.method_1880(info.width);
                        if (info.index < ((List) info.value).size()) {
                            widget2.method_1852(String.valueOf(((List) info.value).get(info.index)));
                        }
                        Predicate<String> processor = (Predicate) ((BiFunction) info.widget).apply(widget2, this.done);
                        widget2.method_1890(processor);
                        resetButton.method_25358(20);
                        resetButton.method_25355(class_2561.method_43470("R").method_27692(class_124.field_1061));
                        class_4185 cycleButton = class_4185.method_46430(class_2561.method_43470(String.valueOf(info.index)).method_27692(class_124.field_1065), button2 -> {
                            if (((List) info.value).contains("")) {
                                ((List) info.value).remove("");
                            }
                            info.index++;
                            if (info.index > ((List) info.value).size()) {
                                info.index = 0;
                            }
                            this.list.clear();
                            fillList();
                        }).method_46434(this.field_22789 - ModuleDescriptor.MODULE_VERSION, 0, 20, 20).method_46431();
                        widget2.method_47400(MidnightConfig.getTooltip(info));
                        this.list.addButton(List.of(widget2, resetButton, cycleButton), name, info);
                    } else if (info.widget != null) {
                        Entry e10 = (Entry) info.field.getAnnotation(Entry.class);
                        if (e10.isSlider()) {
                            class_342Var = new MidnightSliderWidget(this.field_22789 - 160, 0, 150, 20, class_2561.method_30163(info.tempValue), (Double.parseDouble(info.tempValue) - e10.min()) / (e10.max() - e10.min()), info);
                        } else {
                            class_342Var = new class_342(this.field_22793, this.field_22789 - 160, 0, 150, 20, (class_342) null, class_2561.method_30163(info.tempValue));
                        }
                        if (class_342Var instanceof class_342) {
                            class_342 textField = (class_342) class_342Var;
                            textField.method_1880(info.width);
                            textField.method_1852(info.tempValue);
                            Predicate<String> processor2 = (Predicate) ((BiFunction) info.widget).apply(textField, this.done);
                            textField.method_1890(processor2);
                        }
                        class_342Var.method_47400(MidnightConfig.getTooltip(info));
                        if (e10.isColor()) {
                            resetButton.method_25358(20);
                            resetButton.method_25355(class_2561.method_43470("R").method_27692(class_124.field_1061));
                            class_4185 colorButton = class_4185.method_46430(class_2561.method_43470("⬛"), button3 -> {
                            }).method_46434(this.field_22789 - ModuleDescriptor.MODULE_VERSION, 0, 20, 20).method_46431();
                            try {
                                colorButton.method_25355(class_2561.method_43470("⬛").method_10862(class_2583.field_24360.method_36139(Color.decode(info.tempValue).getRGB())));
                            } catch (Exception e11) {
                            }
                            info.colorButton = colorButton;
                            colorButton.field_22763 = false;
                            this.list.addButton(List.of(class_342Var, resetButton, colorButton), name, info);
                        } else {
                            this.list.addButton(List.of(class_342Var, resetButton), name, info);
                        }
                    } else {
                        this.list.addButton(List.of(), name, info);
                    }
                }
                this.list.method_25307(this.scrollProgress);
                updateResetButtons();
            }
        }

        public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
            method_25420(context);
            this.list.method_25394(context, mouseX, mouseY, delta);
            if (this.tabs.size() < 2) {
                context.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 15, 16777215);
            }
            super.method_25394(context, mouseX, mouseY, delta);
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$MidnightConfigListWidget.class */
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigListWidget extends class_4265<ButtonEntry> {
        class_327 textRenderer;

        @Nullable
        public /* bridge */ /* synthetic */ class_364 method_25399() {
            return super.method_25336();
        }

        public MidnightConfigListWidget(class_310 minecraftClient, int i4, int j, int k10, int l10, int m8) {
            super(minecraftClient, i4, j, k10, l10, m8);
            this.field_22744 = false;
            this.textRenderer = minecraftClient.field_1772;
        }

        public int method_25329() {
            return this.field_22742 - 7;
        }

        public void addButton(List<class_339> buttons, class_2561 text, EntryInfo info) {
            method_25321(new ButtonEntry(buttons, text, info));
        }

        public void clear() {
            method_25339();
        }

        public int method_25322() {
            return UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$ButtonEntry.class */
    public static class ButtonEntry extends class_4265.class_4266<ButtonEntry> {
        public final List<class_339> buttons;
        private final class_2561 text;
        public final EntryInfo info;
        private final List<class_339> children = new ArrayList();
        private static final class_327 textRenderer = class_310.method_1551().field_1772;
        public static final Map<class_339, class_2561> buttonsWithText = new HashMap();

        private ButtonEntry(List<class_339> buttons, class_2561 text, EntryInfo info) {
            if (!buttons.isEmpty()) {
                buttonsWithText.put(buttons.get(0), text);
            }
            this.buttons = buttons;
            this.text = text;
            this.info = info;
            this.children.addAll(buttons);
        }

        public void method_25343(class_332 context, int index, int y2, int x3, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            this.buttons.forEach(b10 -> {
                b10.method_46419(y2);
                b10.method_25394(context, mouseX, mouseY, tickDelta);
            });
            if (this.text != null) {
                if (!this.text.getString().contains("spacer") || !this.buttons.isEmpty()) {
                    if (!this.info.centered) {
                        int wrappedY = y2;
                        for (class_5481 orderedText : textRenderer.method_1728(this.text, this.buttons.size() > 1 ? this.buttons.get(1).method_46426() - 24 : class_310.method_1551().method_22683().method_4486() - 24)) {
                            context.method_35720(textRenderer, orderedText, 12, wrappedY + 5, 16777215);
                            wrappedY += 9;
                        }
                        return;
                    }
                    context.method_27535(textRenderer, this.text, (class_310.method_1551().method_22683().method_4486() / 2) - (textRenderer.method_27525(this.text) / 2), y2 + 5, 16777215);
                }
            }
        }

        public List<? extends class_364> method_25396() {
            return this.children;
        }

        public List<? extends class_6379> method_37025() {
            return this.children;
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$MidnightSliderWidget.class */
    public static class MidnightSliderWidget extends class_357 {
        private final EntryInfo info;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Entry f21240e;

        public MidnightSliderWidget(int x3, int y2, int width, int height, class_2561 text, double value, EntryInfo info) {
            super(x3, y2, width, height, text, value);
            this.f21240e = (Entry) info.field.getAnnotation(Entry.class);
            this.info = info;
        }

        protected void method_25346() {
            method_25355(class_2561.method_30163(this.info.tempValue));
        }

        protected void method_25344() {
            if (this.info.field.getType() == Integer.TYPE) {
                this.info.value = Integer.valueOf(Double.valueOf(this.f21240e.min() + (this.field_22753 * (this.f21240e.max() - this.f21240e.min()))).intValue());
            } else if (this.info.field.getType() == Double.TYPE) {
                this.info.value = Double.valueOf(Math.round((this.f21240e.min() + (this.field_22753 * (this.f21240e.max() - this.f21240e.min()))) * ((double) this.f21240e.precision())) / ((double) this.f21240e.precision()));
            } else if (this.info.field.getType() == Float.TYPE) {
                this.info.value = Float.valueOf(Math.round((this.f21240e.min() + (this.field_22753 * (this.f21240e.max() - this.f21240e.min()))) * ((double) this.f21240e.precision())) / this.f21240e.precision());
            }
            this.info.tempValue = String.valueOf(this.info.value);
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/midnightlib-1.4.1-fabric.jar:eu/midnightdust/lib/config/MidnightConfig$HiddenAnnotationExclusionStrategy.class */
    public static class HiddenAnnotationExclusionStrategy implements ExclusionStrategy {
        public boolean shouldSkipClass(Class<?> clazz) {
            return false;
        }

        public boolean shouldSkipField(FieldAttributes fieldAttributes) {
            return fieldAttributes.getAnnotation(Entry.class) == null;
        }
    }
}
