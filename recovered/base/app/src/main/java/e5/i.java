package e5;

import java.util.Locale;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20706g;

    public i(int i4, int i10, String name, String type, String str, boolean z2) {
        m.f(name, "name");
        m.f(type, "type");
        this.f20700a = name;
        this.f20701b = type;
        this.f20702c = z2;
        this.f20703d = i4;
        this.f20704e = str;
        this.f20705f = i10;
        String upperCase = type.toUpperCase(Locale.ROOT);
        m.e(upperCase, "toUpperCase(...)");
        this.f20706g = sg.k.e0(upperCase, "INT", false) ? 3 : (sg.k.e0(upperCase, "CHAR", false) || sg.k.e0(upperCase, "CLOB", false) || sg.k.e0(upperCase, "TEXT", false)) ? 2 : sg.k.e0(upperCase, "BLOB", false) ? 5 : (sg.k.e0(upperCase, "REAL", false) || sg.k.e0(upperCase, "FLOA", false) || sg.k.e0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i) {
                boolean z2 = this.f20703d > 0;
                i iVar = (i) obj;
                int i4 = iVar.f20705f;
                if (z2 == (iVar.f20703d > 0) && m.a(this.f20700a, iVar.f20700a) && this.f20702c == iVar.f20702c) {
                    String str = iVar.f20704e;
                    int i10 = this.f20705f;
                    String str2 = this.f20704e;
                    if ((i10 != 1 || i4 != 2 || str2 == null || f9.f.f(str2, str)) && ((i10 != 2 || i4 != 1 || str == null || f9.f.f(str, str2)) && ((i10 == 0 || i10 != i4 || (str2 == null ? str == null : f9.f.f(str2, str))) && this.f20706g == iVar.f20706g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f20700a.hashCode() * 31) + this.f20706g) * 31) + (this.f20702c ? 1231 : 1237)) * 31) + this.f20703d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(this.f20700a);
        sb2.append("',\n            |   type = '");
        sb2.append(this.f20701b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(this.f20706g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(this.f20702c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(this.f20703d);
        sb2.append("',\n            |   defaultValue = '");
        String str = this.f20704e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return sg.l.H(sg.l.J(sb2.toString()));
    }
}
