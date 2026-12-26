package hg;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f23442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f23444e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, File rootDir) {
        super(rootDir);
        kotlin.jvm.internal.m.f(rootDir, "rootDir");
        this.f23444e = hVar;
    }

    @Override // hg.i
    public final File a() {
        kg.e eVar;
        j jVar = (j) this.f23444e.f23447e;
        boolean z2 = this.f23441b;
        File file = this.f23448a;
        if (!z2) {
            kg.c cVar = jVar.f23451c;
            if (cVar != null && !((Boolean) cVar.invoke(file)).booleanValue()) {
                return null;
            }
            this.f23441b = true;
            return file;
        }
        File[] fileArr = this.f23442c;
        if (fileArr != null && this.f23443d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f23442c = fileArrListFiles;
            if (fileArrListFiles == null && (eVar = jVar.f23452d) != null) {
                eVar.invoke(file, new a(file, 0));
            }
            File[] fileArr2 = this.f23442c;
            if (fileArr2 == null || fileArr2.length == 0) {
                return null;
            }
        }
        File[] fileArr3 = this.f23442c;
        kotlin.jvm.internal.m.c(fileArr3);
        int i4 = this.f23443d;
        this.f23443d = i4 + 1;
        return fileArr3[i4];
    }
}
