package hg;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f23436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f23439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, File rootDir) {
        super(rootDir);
        kotlin.jvm.internal.m.f(rootDir, "rootDir");
        this.f23439f = hVar;
    }

    @Override // hg.i
    public final File a() {
        j jVar = (j) this.f23439f.f23447e;
        boolean z2 = this.f23438e;
        File file = this.f23448a;
        if (!z2 && this.f23436c == null) {
            kg.c cVar = jVar.f23451c;
            if (cVar != null && !((Boolean) cVar.invoke(file)).booleanValue()) {
                return null;
            }
            File[] fileArrListFiles = file.listFiles();
            this.f23436c = fileArrListFiles;
            if (fileArrListFiles == null) {
                kg.e eVar = jVar.f23452d;
                if (eVar != null) {
                    eVar.invoke(file, new a(file, 0));
                }
                this.f23438e = true;
            }
        }
        File[] fileArr = this.f23436c;
        if (fileArr == null || this.f23437d >= fileArr.length) {
            if (this.f23435b) {
                return null;
            }
            this.f23435b = true;
            return file;
        }
        kotlin.jvm.internal.m.c(fileArr);
        int i4 = this.f23437d;
        this.f23437d = i4 + 1;
        return fileArr[i4];
    }
}
