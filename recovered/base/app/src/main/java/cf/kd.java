package cf;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kd extends cg.i implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ String F;
    public final /* synthetic */ od G;
    public final /* synthetic */ Context H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public od f4152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f4154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f4155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4156f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(String str, od odVar, Context context, ag.c cVar) {
        super(2, cVar);
        this.F = str;
        this.G = odVar;
        this.H = context;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        kd kdVar = new kd(this.F, this.G, this.H, cVar);
        kdVar.E = obj;
        return kdVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((kd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[Catch: all -> 0x0183, TRY_LEAVE, TryCatch #1 {all -> 0x0183, blocks: (B:52:0x013e, B:54:0x0150, B:61:0x0185, B:62:0x018c), top: B:76:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0185 A[Catch: all -> 0x0183, TRY_ENTER, TryCatch #1 {all -> 0x0183, blocks: (B:52:0x013e, B:54:0x0150, B:61:0x0185, B:62:0x018c), top: B:76:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x019e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0150, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x01a2, please report this as an issue */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        vf.r rVar;
        Object objI;
        Throwable thB;
        long jCurrentTimeMillis;
        Object objP;
        od odVar;
        Context context;
        int i4;
        String str;
        xc xcVar;
        File filesDir;
        File fileB;
        String str2;
        File file;
        File file2;
        String str3;
        File file3;
        long j;
        xc xcVar2;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.D;
        vf.r rVar2 = vf.r.f34459a;
        String str4 = this.F;
        try {
            try {
                try {
                    try {
                        if (i10 == 0) {
                            n5.y(obj);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            od odVar2 = this.G;
                            Context context2 = this.H;
                            yc ycVar = yc.f5358a;
                            yc.c(str4);
                            this.E = null;
                            this.f4151a = str4;
                            this.f4152b = odVar2;
                            this.f4153c = context2;
                            this.f4156f = jCurrentTimeMillis;
                            this.C = 0;
                            this.D = 1;
                            odVar2.getClass();
                            bh.e eVar = ug.p0.f33590a;
                            objP = ug.e0.P(bh.d.f2868b, new af.t1(str4, odVar2, null), this);
                            if (objP != aVar) {
                                odVar = odVar2;
                                context = context2;
                                i4 = 0;
                                str = str4;
                            }
                            return aVar;
                        }
                        if (i10 == 1) {
                            i4 = this.C;
                            long j10 = this.f4156f;
                            Context context3 = (Context) this.f4153c;
                            od odVar3 = this.f4152b;
                            str = this.f4151a;
                            n5.y(obj);
                            odVar = odVar3;
                            context = context3;
                            jCurrentTimeMillis = j10;
                            objP = obj;
                        } else {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j = this.f4156f;
                            file2 = this.f4155e;
                            file3 = this.f4154d;
                            xcVar2 = (xc) this.f4153c;
                            str3 = this.f4151a;
                            try {
                                n5.y(obj);
                                rVar = rVar2;
                                try {
                                    yc ycVar2 = yc.f5358a;
                                    yc.h(file2, xcVar2, new af.w0(8));
                                    if (file2.renameTo(file3)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    Log.i("McHostPaper", "Paper " + str3 + " build " + xcVar2.f5277b + " ready ahead in " + (System.currentTimeMillis() - j) + " ms");
                                    file2.delete();
                                    objI = rVar;
                                    thB = vf.i.b(objI);
                                    if (thB != null) {
                                        if (thB instanceof CancellationException) {
                                            throw thB;
                                        }
                                        Log.w("McHostPaper", "Paper " + str4 + " not fetched ahead: " + thB);
                                    }
                                    return rVar;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        sg.i iVar = f.f3643a;
                        kotlin.jvm.internal.m.c(filesDir);
                        if (!f.k(filesDir, xcVar, file) && !fileB.isFile()) {
                            File parentFile = fileB.getParentFile();
                            kotlin.jvm.internal.m.c(parentFile);
                            long usableSpace = parentFile.getUsableSpace();
                            Long l10 = xcVar.f5281f;
                            if (usableSpace >= (l10 != null ? l10.longValue() : 536870912L) + 33554432) {
                                long j11 = jCurrentTimeMillis;
                                od odVar4 = odVar;
                                try {
                                    b5.q qVar = new b5.q(odVar4, xcVar, file, null, 11);
                                    this.E = null;
                                    this.f4151a = str2;
                                    this.f4152b = null;
                                    this.f4153c = xcVar;
                                    this.f4154d = fileB;
                                    this.f4155e = file;
                                    this.f4156f = j11;
                                    this.C = i4;
                                    this.D = 2;
                                    List list = od.f4513g;
                                    if (odVar4.h("early download", qVar, this) != aVar) {
                                        str3 = str2;
                                        file3 = fileB;
                                        j = j11;
                                        xcVar2 = xcVar;
                                        file2 = file;
                                        yc ycVar3 = yc.f5358a;
                                        yc.h(file2, xcVar2, new af.w0(8));
                                        if (file2.renameTo(file3)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        Log.i("McHostPaper", "Paper " + str3 + " build " + xcVar2.f5277b + " ready ahead in " + (System.currentTimeMillis() - j) + " ms");
                                        file2.delete();
                                        objI = rVar;
                                        thB = vf.i.b(objI);
                                        if (thB != null) {
                                            if (thB instanceof CancellationException) {
                                                throw thB;
                                            }
                                            Log.w("McHostPaper", "Paper " + str4 + " not fetched ahead: " + thB);
                                        }
                                        return rVar;
                                    }
                                    return aVar;
                                } catch (Throwable th4) {
                                    th = th4;
                                    file2 = file;
                                }
                            }
                            file2 = file;
                            file2.delete();
                            throw th;
                        }
                        file.delete();
                        str4 = str4;
                        objI = rVar;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    file = new File(fileB.getParentFile(), "." + fileB.getName() + ".part");
                } catch (Throwable th6) {
                    th = th6;
                    str4 = str4;
                    objI = n5.i(th);
                }
                xcVar = (xc) objP;
                filesDir = context.getFilesDir();
                zg.d dVar = tk.f4953a;
                fileB = tk.b(context, xcVar);
                str2 = str;
                rVar = rVar2;
            } catch (Throwable th7) {
                th = th7;
                objI = n5.i(th);
            }
        } catch (Throwable th8) {
            th = th8;
            rVar = rVar2;
        }
        thB = vf.i.b(objI);
        if (thB != null) {
            if (thB instanceof CancellationException) {
                throw thB;
            }
            Log.w("McHostPaper", "Paper " + str4 + " not fetched ahead: " + thB);
        }
        return rVar;
    }
}
