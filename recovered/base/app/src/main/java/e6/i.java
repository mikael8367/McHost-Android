package e6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import cf.pc;
import cf.sj;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import df.b2;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.HttpUrl;
import ug.c2;
import ug.e0;
import ug.p0;
import vf.k;
import wf.m;
import zg.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.c f20741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f20742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t6.i f20743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j7 f20744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f20745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f20746g;

    public i(Context context, p6.c cVar, k kVar, k kVar2, k kVar3, b bVar, t6.i iVar) {
        this.f20740a = context;
        this.f20741b = cVar;
        this.f20742c = kVar;
        this.f20743d = iVar;
        c2 c2VarE = e0.e();
        bh.e eVar = p0.f33590a;
        e0.b(sj.q(c2VarE, n.f37547a.f34468e).plus(new b2(this)));
        t6.k kVar4 = new t6.k(this);
        j7 j7Var = new j7(this, kVar4);
        this.f20744e = j7Var;
        we.d dVar = new we.d(bVar);
        dVar.e(new m6.a(2), HttpUrl.class);
        int i4 = 5;
        dVar.e(new m6.a(i4), String.class);
        dVar.e(new m6.a(1), Uri.class);
        int i10 = 4;
        dVar.e(new m6.a(i10), Uri.class);
        int i11 = 3;
        dVar.e(new m6.a(i11), Integer.class);
        int i12 = 0;
        dVar.e(new m6.a(i12), byte[].class);
        l6.c cVar2 = new l6.c();
        ArrayList arrayList = (ArrayList) dVar.f34992d;
        arrayList.add(new vf.g(cVar2, Uri.class));
        arrayList.add(new vf.g(new l6.a(iVar.f32848a), File.class));
        dVar.d(new j6.i(kVar3, kVar2, iVar.f32850c), Uri.class);
        dVar.d(new j6.a(i4), File.class);
        dVar.d(new j6.a(i12), Uri.class);
        dVar.d(new j6.a(i11), Uri.class);
        dVar.d(new j6.a(6), Uri.class);
        dVar.d(new j6.a(i10), Drawable.class);
        dVar.d(new j6.a(1), Bitmap.class);
        dVar.d(new j6.a(2), ByteBuffer.class);
        g6.c cVar3 = new g6.c(iVar.f32851d, iVar.f32852e);
        ArrayList arrayList2 = (ArrayList) dVar.f34994f;
        arrayList2.add(cVar3);
        List listU = pc.u((ArrayList) dVar.f34990b);
        this.f20745f = new b(listU, pc.u((ArrayList) dVar.f34991c), pc.u(arrayList), pc.u((ArrayList) dVar.f34993e), pc.u(arrayList2));
        this.f20746g = m.B0(listU, new k6.f(this, kVar4, j7Var));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d0 A[Catch: all -> 0x00d4, TryCatch #2 {all -> 0x00d4, blocks: (B:43:0x00c6, B:45:0x00d0, B:48:0x00d9, B:50:0x00e4, B:51:0x00e7), top: B:97:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4 A[Catch: all -> 0x00d4, TryCatch #2 {all -> 0x00d4, blocks: (B:43:0x00c6, B:45:0x00d0, B:48:0x00d9, B:50:0x00e4, B:51:0x00e7), top: B:97:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 A[Catch: all -> 0x0160, TryCatch #1 {all -> 0x0160, blocks: (B:61:0x012e, B:63:0x0134, B:70:0x0156, B:66:0x0143, B:69:0x0150, B:75:0x0162, B:77:0x0166), top: B:96:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143 A[Catch: all -> 0x0160, TryCatch #1 {all -> 0x0160, blocks: (B:61:0x012e, B:63:0x0134, B:70:0x0156, B:66:0x0143, B:69:0x0150, B:75:0x0162, B:77:0x0166), top: B:96:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0150 A[Catch: all -> 0x0160, TryCatch #1 {all -> 0x0160, blocks: (B:61:0x012e, B:63:0x0134, B:70:0x0156, B:66:0x0143, B:69:0x0150, B:75:0x0162, B:77:0x0166), top: B:96:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0162 A[Catch: all -> 0x0160, TryCatch #1 {all -> 0x0160, blocks: (B:61:0x012e, B:63:0x0134, B:70:0x0156, B:66:0x0143, B:69:0x0150, B:75:0x0162, B:77:0x0166), top: B:96:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0166 A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #1 {all -> 0x0160, blocks: (B:61:0x012e, B:63:0x0134, B:70:0x0156, B:66:0x0143, B:69:0x0150, B:75:0x0162, B:77:0x0166), top: B:96:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x018b A[Catch: all -> 0x019a, TryCatch #5 {all -> 0x019a, blocks: (B:86:0x0187, B:88:0x018b, B:91:0x019c, B:92:0x01a5), top: B:103:0x0187 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x019c A[Catch: all -> 0x019a, TryCatch #5 {all -> 0x019a, blocks: (B:86:0x0187, B:88:0x018b, B:91:0x019c, B:92:0x01a5), top: B:103:0x0187 }] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bc, code lost:
    
        if (cf.jg.a(r0, r2) == r3) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(e6.i r20, p6.i r21, int r22, cg.c r23) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e6.i.a(e6.i, p6.i, int, cg.c):java.lang.Object");
    }

    public static void b(p6.e eVar, r6.a aVar, c cVar) {
        p6.i iVar = eVar.f29657b;
        if (aVar instanceof f6.m) {
            s6.f fVarA = iVar.f29683g.a((f6.m) aVar, eVar);
            if (!(fVarA instanceof s6.d)) {
                cVar.getClass();
                fVarA.a();
            }
        }
        cVar.getClass();
        iVar.getClass();
    }
}
