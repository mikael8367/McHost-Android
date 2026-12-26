package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ri {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lj f4788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4790e;

    public ri(String str, List list, lj software, String str2, String str3) {
        kotlin.jvm.internal.m.f(software, "software");
        this.f4786a = str;
        this.f4787b = list;
        this.f4788c = software;
        this.f4789d = str2;
        this.f4790e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri)) {
            return false;
        }
        ri riVar = (ri) obj;
        return kotlin.jvm.internal.m.a(this.f4786a, riVar.f4786a) && this.f4787b.equals(riVar.f4787b) && this.f4788c == riVar.f4788c && kotlin.jvm.internal.m.a(this.f4789d, riVar.f4789d) && kotlin.jvm.internal.m.a(this.f4790e, riVar.f4790e);
    }

    public final int hashCode() {
        String str = this.f4786a;
        int iHashCode = (this.f4788c.hashCode() + ((this.f4787b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31;
        String str2 = this.f4789d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4790e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaArgLaunch(relativeArgFilePath=");
        sb2.append(this.f4786a);
        sb2.append(", userJvmArgFilePaths=");
        sb2.append(this.f4787b);
        sb2.append(", software=");
        sb2.append(this.f4788c);
        sb2.append(", minecraftVersion=");
        sb2.append(this.f4789d);
        sb2.append(", unsupportedMessage=");
        return l.c.m(sb2, this.f4790e, ')');
    }
}
