package lf;

import cf.th;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f27213a = wf.l.W(new String[]{"PAPER", "PURPUR"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f27214b = wf.l.W(new String[]{"T_SURVIVAL", "T_CREATIVE", "T_SKYBLOCK"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile String f27215c;

    static {
        l0.p.M(Boolean.FALSE, l0.o0.f26392e);
    }

    public static ArrayList a(boolean z2) {
        List listF = th.F("PAPER", "BEDROCK", "MODPACK", "PURPUR", "LIGHT", "RESTORE", "CUSTOM");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (!kotlin.jvm.internal.m.a((String) obj, "LIGHT") || z2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Set b() {
        return f27213a;
    }

    public static Set c() {
        return f27214b;
    }
}
