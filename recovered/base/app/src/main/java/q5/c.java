package q5;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f30326c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30328b;

    public c(String str, String str2) {
        this.f30327a = str;
        this.f30328b = str2;
        f30326c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f30324a;
        String str = this.f30328b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && hashSet.contains(str.concat(":dev"));
    }
}
