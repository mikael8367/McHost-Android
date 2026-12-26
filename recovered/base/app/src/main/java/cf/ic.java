package cf;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ic extends cg.i implements kg.e {
    public final /* synthetic */ ParcelFileDescriptor.AutoCloseInputStream C;
    public final /* synthetic */ File D;
    public final /* synthetic */ int[] E;
    public final /* synthetic */ ParcelFileDescriptor.AutoCloseOutputStream F;
    public final /* synthetic */ File G;
    public final /* synthetic */ File H;
    public final /* synthetic */ kotlin.jvm.internal.x I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f3984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptor.AutoCloseInputStream f3988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream2, File file, int[] iArr, ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream, File file2, File file3, kotlin.jvm.internal.x xVar, ag.c cVar) {
        super(2, cVar);
        this.f3988f = autoCloseInputStream;
        this.C = autoCloseInputStream2;
        this.D = file;
        this.E = iArr;
        this.F = autoCloseOutputStream;
        this.G = file2;
        this.H = file3;
        this.I = xVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ic icVar = new ic(this.f3988f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, cVar);
        icVar.f3987e = obj;
        return icVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ic) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f7, code lost:
    
        if (ug.e0.P(r3, r4, r17) == r2) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ic.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
