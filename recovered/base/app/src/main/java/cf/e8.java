package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e8 extends i8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f3595c;

    /* JADX WARN: Illegal instructions before constructor call */
    public e8(File file, String name) {
        String name2;
        kotlin.jvm.internal.m.f(name, "name");
        super("SUSPECT:".concat((file == null || (name2 = file.getName()) == null) ? name : name2));
        this.f3594b = name;
        this.f3595c = file;
    }
}
