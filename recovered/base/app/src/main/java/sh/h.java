package sh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f32247g = Collections.unmodifiableList(Arrays.asList("INVALID", "BASIC", "RULE_START", "BLOCK_START", "PLUS_BLOCK_START", "STAR_BLOCK_START", "TOKEN_START", "RULE_STOP", "BLOCK_END", "STAR_LOOP_BACK", "STAR_LOOP_ENTRY", "PLUS_LOOP_BACK", "LOOP_END"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32250c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public uh.d f32253f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f32248a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32249b = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32251d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f32252e = new ArrayList(4);

    public final void a(g1 g1Var) {
        ArrayList arrayList = this.f32252e;
        int size = arrayList.size();
        int i4 = 0;
        if (arrayList.isEmpty()) {
            this.f32251d = g1Var.b();
        } else if (this.f32251d != g1Var.b()) {
            System.err.format(Locale.getDefault(), "ATN state %d has both epsilon and non-epsilon transitions.\n", Integer.valueOf(this.f32249b));
            this.f32251d = false;
        }
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj = arrayList.get(i4);
            i4++;
            g1 g1Var2 = (g1) obj;
            if (g1Var2.f32246a.f32249b == g1Var.f32246a.f32249b) {
                if (g1Var2.c() != null && g1Var.c() != null && g1Var2.c().equals(g1Var.c())) {
                    return;
                }
                if (g1Var2.b() && g1Var.b()) {
                    return;
                }
            }
        }
        arrayList.add(size, g1Var);
    }

    public abstract int b();

    public final g1 c(int i4) {
        return (g1) this.f32252e.get(i4);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h) && this.f32249b == ((h) obj).f32249b;
    }

    public final int hashCode() {
        return this.f32249b;
    }

    public final String toString() {
        return String.valueOf(this.f32249b);
    }
}
