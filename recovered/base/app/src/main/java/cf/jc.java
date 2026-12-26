package cf;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jc implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4062a;

    public /* synthetic */ jc(int i4) {
        this.f4062a = i4;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f4062a) {
            case 0:
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                return sg.r.Y(name, "entity_collision_optimizer-", false) && hg.l.v(file).equalsIgnoreCase("jar");
            case 1:
                String name2 = file.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                return sg.r.Y(name2, "c2me-", false) && hg.l.v(file).equalsIgnoreCase("jar");
            case 2:
                return file.isFile() && hg.l.v(file).equalsIgnoreCase("jar");
            case 3:
                return file.isFile() && hg.l.v(file).equalsIgnoreCase("jar");
            case 4:
                return file.isFile() && a4.a.z(file, "getName(...)", ".txt", true);
            default:
                if (!file.isFile() || !a4.a.z(file, "getName(...)", ".json", false)) {
                    return false;
                }
                long length = file.length();
                return 1 <= length && length < 2000001;
        }
    }
}
