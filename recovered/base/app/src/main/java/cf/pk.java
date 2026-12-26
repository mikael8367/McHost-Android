package cf;

import android.content.Context;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.mcdroid.service.ServerProcess;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class pk extends cg.i implements kg.e {
    public Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4637a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f4638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f4640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(qk qkVar, String str, boolean z2, xe.g gVar, ServerProcess serverProcess, File file, ag.c cVar) {
        super(2, cVar);
        this.D = qkVar;
        this.f4642f = str;
        this.f4641e = z2;
        this.f4640d = gVar;
        this.E = serverProcess;
        this.f4638b = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4637a) {
            case 0:
                return new pk((qk) this.D, this.f4642f, this.f4641e, this.f4640d, (ServerProcess) this.E, this.f4638b, cVar);
            default:
                return new pk((gf.z) this.C, this.f4640d, this.f4641e, (xe.g) this.D, this.f4642f, (File) this.E, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4637a) {
            case 0:
                break;
        }
        return ((pk) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x021f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0248  */
    /* JADX WARN: Code duplicated, block: B:86:0x024e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0251  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        File fileW;
        bg.a aVar;
        String str;
        vf.r rVar;
        xe.g gVar;
        bg.a aVar2;
        xe.g gVar2;
        String str2;
        Object objP;
        switch (this.f4637a) {
            case 0:
                vf.r rVar2 = vf.r.f34459a;
                Object obj2 = bg.a.f2840a;
                int i4 = this.f4639c;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            n5.y(obj);
                        } else {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                e = (Exception) this.C;
                                n5.y(obj);
                                throw new IllegalStateException("Whitelist saved, but could not be applied. The server was stopped if running; retry saving before starting it. " + e.getMessage(), e);
                            }
                            n5.y(obj);
                        }
                        obj2 = rVar2;
                        return obj2;
                    }
                    n5.y(obj);
                    kj kjVar = ((qk) this.D).f4720a;
                    String str3 = this.f4642f;
                    boolean z2 = this.f4641e;
                    String str4 = this.f4640d.f35968p;
                    this.f4639c = 1;
                    Object objJ = th.J(this, (AppDatabase_Impl) kjVar.f4173a.f35031a, new we.l(str4, 0, str3, z2), false, true);
                    if (objJ != obj2) {
                        objJ = rVar2;
                    }
                    if (objJ == obj2) {
                        return obj2;
                    }
                    ServerProcess serverProcess = (ServerProcess) this.E;
                    if (serverProcess != null) {
                        serverProcess.f18738f = this.f4640d;
                    }
                    j5.G(this.f4638b, this.f4640d);
                    ServerProcess serverProcess2 = (ServerProcess) this.E;
                    if (serverProcess2 == null) {
                        return null;
                    }
                    xe.g gVar3 = this.f4640d;
                    this.f4639c = 2;
                    if (serverProcess2.b0(gVar3, this) == obj2) {
                        return obj2;
                    }
                    obj2 = rVar2;
                    return obj2;
                } catch (Exception e10) {
                    e = e10;
                    ServerProcess serverProcess3 = (ServerProcess) this.E;
                    if (serverProcess3 != null) {
                        this.C = e;
                        this.f4639c = 3;
                        if (serverProcess3.G0(this) == obj2) {
                            return obj2;
                        }
                    }
                }
            default:
                xe.g gVar4 = this.f4640d;
                vf.r rVar3 = vf.r.f34459a;
                xe.g gVar5 = (xe.g) this.D;
                gf.z zVar = (gf.z) this.C;
                p4 p4Var = zVar.f22866b;
                Context context = zVar.f22874k;
                bg.a aVar3 = bg.a.f2840a;
                int i10 = this.f4639c;
                if (i10 == 0) {
                    n5.y(obj);
                    ag.h context2 = getContext();
                    p4Var.getClass();
                    fileW = p4.w(context, gVar4);
                    if (!this.f4641e) {
                        aVar = aVar3;
                        xe.g gVar6 = gVar4;
                        str = "Check failed.";
                        p4Var.getClass();
                        File fileW2 = p4.w(context, gVar5);
                        File backup = (File) this.E;
                        z3 z3Var = new z3(20, context2);
                        kotlin.jvm.internal.m.f(backup, "backup");
                        sg.i iVar = yk.f5393a;
                        wk wkVarH = yk.h(backup, z3Var);
                        z7.e0.o(gVar5, wkVarH);
                        if (Files.isSymbolicLink(fileW.toPath()) || Files.isSymbolicLink(fileW2.toPath())) {
                            throw new IllegalStateException("Unsafe server directory");
                        }
                        d.Z(fileW);
                        String str5 = gVar5.f35972t;
                        if (str5 == null) {
                            str5 = "server.jar";
                        }
                        File file = new File(fileW2, str5);
                        if (Files.isSymbolicLink(file.toPath()) || !kotlin.jvm.internal.m.a(file.getCanonicalFile().getParentFile(), fileW2.getCanonicalFile())) {
                            throw new IllegalStateException("Unsafe Paper JAR path");
                        }
                        vk vkVar = wkVarH.f5225c;
                        if (vkVar == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        rVar = rVar3;
                        xc xcVar = new xc(vkVar.f5124b, vkVar.f5125c, "", "server.jar", vkVar.f5127e, Long.valueOf(file.length()), vkVar.f5126d);
                        yc ycVar = yc.f5358a;
                        yc.h(file, xcVar, z3Var);
                        File file2 = new File(fileW, "server.jar");
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    z3Var.invoke();
                                    int i11 = fileInputStream.read(bArr);
                                    if (i11 >= 0) {
                                        fileOutputStream.write(bArr, 0, i11);
                                        gVar6 = gVar6;
                                    } else {
                                        gVar = gVar6;
                                        fileOutputStream.getFD().sync();
                                        fileOutputStream.close();
                                        fileInputStream.close();
                                        yc ycVar2 = yc.f5358a;
                                        yc.h(file2, xcVar, z3Var);
                                        if (wkVarH.f5226d == null) {
                                            sg.i iVar2 = yk.f5393a;
                                            yk.g(backup, new File(fileW, "world"), z3Var);
                                        } else {
                                            sg.i iVar3 = yk.f5393a;
                                            List list = yk.h(backup, z3Var).f5226d;
                                            if (list == null) {
                                                throw new IllegalStateException("Unknown backup format");
                                            }
                                            File canonicalFile = fileW.getCanonicalFile();
                                            if (!canonicalFile.isDirectory()) {
                                                throw new IllegalStateException(str);
                                            }
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                if (new File(canonicalFile, (String) it.next()).exists()) {
                                                    throw new IllegalStateException("Restore destination already exists");
                                                }
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            try {
                                                Iterator it2 = list.iterator();
                                                while (it2.hasNext()) {
                                                    String str6 = (String) it2.next();
                                                    File file3 = new File(canonicalFile, ".restore-" + UUID.randomUUID() + ".part");
                                                    try {
                                                        yk.b(new File(backup, str6), file3, null, z3Var);
                                                        if (!new File(file3, ".mchost-backup-v1").delete()) {
                                                            throw new IllegalStateException("Could not finish restored world");
                                                        }
                                                        z3Var.invoke();
                                                        Iterator it3 = it2;
                                                        Files.move(file3.toPath(), new File(canonicalFile, str6).toPath(), StandardCopyOption.ATOMIC_MOVE);
                                                        arrayList.add(new File(canonicalFile, str6));
                                                        hg.l.u(file3);
                                                        it2 = it3;
                                                    } catch (Throwable th2) {
                                                        hg.l.u(file3);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                int size = arrayList.size();
                                                int i12 = 0;
                                                while (i12 < size) {
                                                    Object obj3 = arrayList.get(i12);
                                                    i12++;
                                                    hg.l.u((File) obj3);
                                                }
                                                throw th3;
                                            }
                                        }
                                        if (qf.t.C(context, fileW)) {
                                            throw new IllegalStateException(str);
                                        }
                                        jj jjVar = zVar.f22868d;
                                        Context context3 = zVar.f22874k;
                                        this.f4638b = null;
                                        this.f4639c = 2;
                                        of ofVar = new of(28);
                                        jjVar.getClass();
                                        bh.e eVar = ug.p0.f33590a;
                                        objP = ug.e0.P(bh.d.f2868b, new ij(gVar, ofVar, jjVar, context3, null), this);
                                        if (objP != bg.a.f2840a) {
                                            objP = rVar;
                                        }
                                        if (objP != aVar) {
                                            return rVar;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        v6.a.e(fileInputStream, th);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    v6.a.e(fileOutputStream, th5);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                    wa waVar = zVar.f22871g;
                    aVar2 = aVar3;
                    gVar2 = gVar4;
                    String str7 = this.f4642f;
                    this.f4638b = fileW;
                    this.f4639c = 1;
                    waVar.getClass();
                    str2 = "Check failed.";
                    Object objY = waVar.y(gVar5.f35954a, new ka(str7, gVar2, gVar5, fileW, waVar, (ag.c) null), this);
                    if (objY != aVar2) {
                        objY = rVar3;
                    }
                    if (objY == aVar2) {
                        aVar = aVar2;
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar3;
                }
                File file4 = this.f4638b;
                n5.y(obj);
                fileW = file4;
                aVar2 = aVar3;
                str2 = "Check failed.";
                gVar2 = gVar4;
                rVar = rVar3;
                aVar = aVar2;
                str = str2;
                gVar = gVar2;
                if (qf.t.C(context, fileW)) {
                    throw new IllegalStateException(str);
                }
                jj jjVar2 = zVar.f22868d;
                Context context4 = zVar.f22874k;
                this.f4638b = null;
                this.f4639c = 2;
                of ofVar2 = new of(28);
                jjVar2.getClass();
                bh.e eVar2 = ug.p0.f33590a;
                objP = ug.e0.P(bh.d.f2868b, new ij(gVar, ofVar2, jjVar2, context4, null), this);
                if (objP != bg.a.f2840a) {
                    objP = rVar;
                }
                if (objP != aVar) {
                    return rVar;
                }
                return aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(gf.z zVar, xe.g gVar, boolean z2, xe.g gVar2, String str, File file, ag.c cVar) {
        super(2, cVar);
        this.C = zVar;
        this.f4640d = gVar;
        this.f4641e = z2;
        this.D = gVar2;
        this.f4642f = str;
        this.E = file;
    }
}
