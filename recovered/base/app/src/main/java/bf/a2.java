package bf;

import android.content.Context;
import cf.n5;
import cf.y6;
import cf.z6;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2336a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(int i4, ag.c cVar, RealCall realCall) {
        super(2, cVar);
        this.f2341f = realCall;
        this.f2339d = i4;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:113:0x030b  */
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:132:0x037f  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ab A[Catch: all -> 0x03b9, TryCatch #5 {all -> 0x03b9, blocks: (B:135:0x039f, B:137:0x03ab, B:139:0x03b1, B:142:0x03bc, B:144:0x03c8, B:146:0x03d2, B:149:0x03de, B:151:0x03e8, B:152:0x03eb, B:156:0x03fc, B:160:0x040d, B:162:0x041b, B:168:0x0429), top: B:332:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03c8 A[Catch: all -> 0x03b9, TryCatch #5 {all -> 0x03b9, blocks: (B:135:0x039f, B:137:0x03ab, B:139:0x03b1, B:142:0x03bc, B:144:0x03c8, B:146:0x03d2, B:149:0x03de, B:151:0x03e8, B:152:0x03eb, B:156:0x03fc, B:160:0x040d, B:162:0x041b, B:168:0x0429), top: B:332:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:149:0x03de A[Catch: all -> 0x03b9, TRY_ENTER, TryCatch #5 {all -> 0x03b9, blocks: (B:135:0x039f, B:137:0x03ab, B:139:0x03b1, B:142:0x03bc, B:144:0x03c8, B:146:0x03d2, B:149:0x03de, B:151:0x03e8, B:152:0x03eb, B:156:0x03fc, B:160:0x040d, B:162:0x041b, B:168:0x0429), top: B:332:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03e8 A[Catch: all -> 0x03b9, TryCatch #5 {all -> 0x03b9, blocks: (B:135:0x039f, B:137:0x03ab, B:139:0x03b1, B:142:0x03bc, B:144:0x03c8, B:146:0x03d2, B:149:0x03de, B:151:0x03e8, B:152:0x03eb, B:156:0x03fc, B:160:0x040d, B:162:0x041b, B:168:0x0429), top: B:332:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:155:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x040a  */
    /* JADX WARN: Code duplicated, block: B:159:0x040b  */
    /* JADX WARN: Code duplicated, block: B:162:0x041b A[Catch: all -> 0x03b9, TryCatch #5 {all -> 0x03b9, blocks: (B:135:0x039f, B:137:0x03ab, B:139:0x03b1, B:142:0x03bc, B:144:0x03c8, B:146:0x03d2, B:149:0x03de, B:151:0x03e8, B:152:0x03eb, B:156:0x03fc, B:160:0x040d, B:162:0x041b, B:168:0x0429), top: B:332:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0427  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0470  */
    /* JADX WARN: Code duplicated, block: B:177:0x0498  */
    /* JADX WARN: Code duplicated, block: B:178:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x0070 A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x054a A[EDGE_INSN: B:221:0x054a->B:222:0x0553 BREAK  A[LOOP:3: B:206:0x04fb->B:217:0x053e]] */
    /* JADX WARN: Code duplicated, block: B:225:0x0561 A[LOOP:4: B:223:0x055b->B:225:0x0561, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x0577  */
    /* JADX WARN: Code duplicated, block: B:232:0x0592  */
    /* JADX WARN: Code duplicated, block: B:235:0x05af  */
    /* JADX WARN: Code duplicated, block: B:248:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6 A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x068a  */
    /* JADX WARN: Code duplicated, block: B:291:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:297:0x06b6 A[Catch: all -> 0x06c5, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x06c0 A[Catch: all -> 0x06c5, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x06c7 A[Catch: all -> 0x06c5, TRY_LEAVE, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x06cb A[Catch: all -> 0x06c5, TRY_ENTER, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x06cf A[Catch: all -> 0x06c5, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x06d4 A[Catch: all -> 0x06c5, TRY_LEAVE, TryCatch #3 {all -> 0x06c5, blocks: (B:295:0x06b2, B:297:0x06b6, B:299:0x06c0, B:302:0x06c7, B:305:0x06cb, B:307:0x06cf, B:308:0x06d4), top: B:328:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x06ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:328:0x06b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6 A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0104 A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:350:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x010a  */
    /* JADX WARN: Code duplicated, block: B:38:0x011a A[Catch: Exception -> 0x006d, TryCatch #1 {Exception -> 0x006d, blocks: (B:18:0x0051, B:21:0x0070, B:23:0x0086, B:25:0x00b6, B:30:0x00ee, B:32:0x00f6, B:34:0x0104, B:36:0x010c, B:38:0x011a, B:40:0x0122, B:26:0x00bf, B:27:0x00c5, B:29:0x00de), top: B:324:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0120  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151 A[Catch: Exception -> 0x014e, TRY_LEAVE, TryCatch #0 {Exception -> 0x014e, blocks: (B:44:0x0134, B:47:0x0151, B:57:0x01a9, B:60:0x01b2, B:64:0x01b8, B:65:0x01bb, B:62:0x01b6, B:48:0x0164, B:49:0x016e, B:51:0x0174, B:53:0x0182, B:55:0x019c), top: B:323:0x0134, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0174 A[Catch: all -> 0x01af, TryCatch #6 {all -> 0x01af, blocks: (B:48:0x0164, B:49:0x016e, B:51:0x0174, B:53:0x0182, B:55:0x019c), top: B:334:0x0164, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0215  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:80:0x0236  */
    /* JADX WARN: Code duplicated, block: B:83:0x0247  */
    /* JADX WARN: Code duplicated, block: B:86:0x0253  */
    /* JADX WARN: Code duplicated, block: B:89:0x0265  */
    /* JADX WARN: Code duplicated, block: B:92:0x0281  */
    /* JADX WARN: Code duplicated, block: B:93:0x0284  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0, types: [android.content.BroadcastReceiver, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:314:0x06e8 -> B:316:0x06eb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object j(java.lang.Object r54) {
        /*
            Method dump skipped, instruction units count: 1779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.a2.j(java.lang.Object):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2336a) {
            case 0:
                a2 a2Var = new a2((c2) this.f2341f, cVar);
                a2Var.f2338c = obj;
                return a2Var;
            case 1:
                a2 a2Var2 = new a2(this.f2339d, cVar, (RealCall) this.f2341f);
                a2Var2.f2338c = obj;
                return a2Var2;
            case 2:
                return new a2((String) this.f2340e, (String) this.f2341f, (z6) this.f2338c, this.f2339d, cVar);
            case 3:
                a2 a2Var3 = new a2((ServerProcess) this.f2340e, (bi.c) this.f2341f, this.f2339d, cVar);
                a2Var3.f2338c = obj;
                return a2Var3;
            default:
                return new a2((xg.g[]) this.f2340e, this.f2339d, (AtomicInteger) this.f2341f, (wg.h) this.f2338c, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2336a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((a2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x02b8 A[Catch: all -> 0x026b, TryCatch #6 {all -> 0x026b, blocks: (B:182:0x0266, B:189:0x027d, B:198:0x02a8, B:200:0x02ae, B:203:0x02b8, B:204:0x02bc, B:206:0x02c2, B:208:0x02d9, B:192:0x0288, B:194:0x0293), top: B:223:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:206:0x02c2 A[Catch: all -> 0x026b, TryCatch #6 {all -> 0x026b, blocks: (B:182:0x0266, B:189:0x027d, B:198:0x02a8, B:200:0x02ae, B:203:0x02b8, B:204:0x02bc, B:206:0x02c2, B:208:0x02d9, B:192:0x0288, B:194:0x0293), top: B:223:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:237:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[LOOP:1: B:204:0x02bc->B:238:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[RETURN, SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c2 c2Var;
        int i4;
        Iterable iterable;
        Iterator it;
        String str;
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        int i10;
        Object objI5;
        switch (this.f2336a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f2339d;
                try {
                    if (i11 == 0) {
                        n5.y(obj);
                        c2 c2Var2 = (c2) this.f2341f;
                        c2Var2.f2367b.getClass();
                        if (q0.d() != null) {
                            x0 x0Var = c2Var2.f2370e;
                            this.f2338c = null;
                            this.f2340e = c2Var2;
                            this.f2337b = 0;
                            this.f2339d = 1;
                            Object objE = x0Var.e(this);
                            if (objE == aVar) {
                                return aVar;
                            }
                            c2Var = c2Var2;
                            obj = objE;
                            i4 = 0;
                            iterable = (Iterable) obj;
                            if (iterable instanceof Collection) {
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                    str = ((r0) it.next()).f2689c;
                                    c2Var.f2367b.getClass();
                                    if (kotlin.jvm.internal.m.a(str, q0.d())) {
                                        this.f2338c = null;
                                        this.f2340e = null;
                                        this.f2337b = i4;
                                        this.f2339d = 2;
                                        if (c2Var.s(this) == aVar) {
                                            return aVar;
                                        }
                                    }
                                }
                            } else {
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                    str = ((r0) it.next()).f2689c;
                                    c2Var.f2367b.getClass();
                                    if (kotlin.jvm.internal.m.a(str, q0.d())) {
                                        this.f2338c = null;
                                        this.f2340e = null;
                                        this.f2337b = i4;
                                        this.f2339d = 2;
                                        if (c2Var.s(this) == aVar) {
                                            return aVar;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (i11 == 1) {
                        i4 = this.f2337b;
                        c2Var = (c2) this.f2340e;
                        n5.y(obj);
                        iterable = (Iterable) obj;
                        if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            it = iterable.iterator();
                            while (it.hasNext()) {
                                str = ((r0) it.next()).f2689c;
                                c2Var.f2367b.getClass();
                                if (kotlin.jvm.internal.m.a(str, q0.d())) {
                                    this.f2338c = null;
                                    this.f2340e = null;
                                    this.f2337b = i4;
                                    this.f2339d = 2;
                                    if (c2Var.s(this) == aVar) {
                                        return aVar;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return vf.r.f34459a;
            case 1:
                ug.c0 c0Var = (ug.c0) this.f2338c;
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f2337b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        byte[] bArr = (byte[]) ((Serializable) this.f2340e);
                        n5.y(obj);
                        return bArr;
                    }
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = (Throwable) ((Serializable) this.f2340e);
                    n5.y(obj);
                    throw th3;
                }
                n5.y(obj);
                ug.b2 b2VarD = ug.e0.D(c0Var, null, ug.d0.f33525d, new cf.m(1, null, (RealCall) this.f2341f), 1);
                try {
                    Response responseA = ((RealCall) this.f2341f).a();
                    int i13 = this.f2339d;
                    try {
                        int i14 = responseA.f29035d;
                        if (i14 == 429) {
                            String str2 = "CurseForge is busy. Wait a minute and retry.";
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.cf_e_busy);
                                } catch (Throwable th4) {
                                    objI = n5.i(th4);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                String str3 = (String) objI;
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                break;
                            }
                            throw new cf.h3(str2, "RATE_LIMIT");
                        }
                        if (i14 == 404) {
                            String str4 = "Not found on CurseForge.";
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI2 = context2.getString(R.string.cf_e_not_found);
                                } catch (Throwable th5) {
                                    objI2 = n5.i(th5);
                                }
                                if (objI2 instanceof vf.h) {
                                    objI2 = null;
                                }
                                String str5 = (String) objI2;
                                if (str5 != null) {
                                    str4 = str5;
                                }
                                break;
                            }
                            throw new cf.h3(str4, "NOT_FOUND");
                        }
                        String str6 = "UNAVAILABLE";
                        String str7 = "CurseForge is temporarily unavailable. Retry later.";
                        if (!responseA.I() && (206 > (i10 = responseA.f29035d) || i10 >= 207)) {
                            StringBuilder sb2 = new StringBuilder();
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI5 = context3.getString(R.string.cf_unavailable);
                                } catch (Throwable th6) {
                                    objI5 = n5.i(th6);
                                }
                                if (objI5 instanceof vf.h) {
                                    objI5 = null;
                                }
                                String str8 = (String) objI5;
                                if (str8 != null) {
                                    str7 = str8;
                                }
                                break;
                            }
                            sb2.append(str7);
                            sb2.append(" (HTTP ");
                            sb2.append(responseA.f29035d);
                            sb2.append(')');
                            String string = sb2.toString();
                            int i15 = responseA.f29035d;
                            if (i15 != 408 && i15 < 500) {
                                str6 = "HTTP_" + responseA.f29035d;
                            }
                            throw new cf.h3(string, str6);
                        }
                        ResponseBody responseBody = responseA.C;
                        if (responseBody == null) {
                            Context context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI3 = context4.getString(R.string.cf_unavailable);
                                } catch (Throwable th7) {
                                    objI3 = n5.i(th7);
                                }
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                String str9 = (String) objI3;
                                if (str9 != null) {
                                    str7 = str9;
                                }
                                break;
                            }
                            throw new cf.h3(str7, "UNAVAILABLE");
                        }
                        InputStream inputStreamK = responseBody.k();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[16384];
                            while (true) {
                                ug.e0.o(c0Var.getCoroutineContext());
                                int i16 = inputStreamK.read(bArr2);
                                if (i16 < 0) {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    inputStreamK.close();
                                    responseA.close();
                                    this.f2338c = null;
                                    this.f2340e = byteArray;
                                    this.f2337b = 1;
                                    return ug.e0.l(b2VarD, this) == aVar2 ? aVar2 : byteArray;
                                }
                                if (byteArrayOutputStream.size() + i16 > i13) {
                                    Context context5 = qf.c.f30553c;
                                    if (context5 != null) {
                                        try {
                                            objI4 = context5.getString(R.string.cf_unavailable);
                                        } catch (Throwable th8) {
                                            objI4 = n5.i(th8);
                                        }
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        String str10 = (String) objI4;
                                        if (str10 != null) {
                                            str7 = str10;
                                        }
                                        break;
                                    }
                                    throw new cf.h3(str7, "TOO_LARGE");
                                }
                                byteArrayOutputStream.write(bArr2, 0, i16);
                                try {
                                    throw th;
                                } catch (Throwable th9) {
                                    v6.a.e(responseA, th);
                                    throw th9;
                                }
                            }
                        } catch (Throwable th10) {
                            try {
                                throw th10;
                            } catch (Throwable th11) {
                                v6.a.e(inputStreamK, th10);
                                throw th11;
                            }
                        }
                    } catch (Throwable th12) {
                        throw th12;
                    }
                } catch (Throwable th13) {
                    this.f2338c = null;
                    this.f2340e = th13;
                    this.f2337b = 2;
                    if (ug.e0.l(b2VarD, this) == aVar2) {
                        return aVar2;
                    }
                    throw th13;
                }
                this.f2338c = null;
                this.f2340e = th13;
                this.f2337b = 2;
                if (ug.e0.l(b2VarD, this) == aVar2) {
                    return aVar2;
                }
                throw th13;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i17 = this.f2337b;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                y6 y6Var = new y6((String) this.f2340e, (String) this.f2341f, (z6) this.f2338c, this.f2339d, null);
                this.f2337b = 1;
                Object objM = ug.e0.m(y6Var, this);
                return objM == aVar3 ? aVar3 : objM;
            case 3:
                return j(obj);
            default:
                AtomicInteger atomicInteger = (AtomicInteger) this.f2341f;
                wg.h hVar = (wg.h) this.f2338c;
                bg.a aVar4 = bg.a.f2840a;
                int i18 = this.f2337b;
                try {
                    if (i18 == 0) {
                        n5.y(obj);
                        xg.g[] gVarArr = (xg.g[]) this.f2340e;
                        int i19 = this.f2339d;
                        xg.g gVar = gVarArr[i19];
                        yg.m mVar = new yg.m(hVar, i19);
                        this.f2337b = 1;
                        if (gVar.collect(mVar, this) == aVar4) {
                            return aVar4;
                        }
                    } else {
                        if (i18 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        hVar.j(null);
                    }
                    return vf.r.f34459a;
                } catch (Throwable th14) {
                    if (atomicInteger.decrementAndGet() != 0) {
                        throw th14;
                    }
                    hVar.j(null);
                    throw th14;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c2 c2Var, ag.c cVar) {
        super(2, cVar);
        this.f2341f = c2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(ServerProcess serverProcess, bi.c cVar, int i4, ag.c cVar2) {
        super(2, cVar2);
        this.f2340e = serverProcess;
        this.f2341f = cVar;
        this.f2339d = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(String str, String str2, z6 z6Var, int i4, ag.c cVar) {
        super(2, cVar);
        this.f2340e = str;
        this.f2341f = str2;
        this.f2338c = z6Var;
        this.f2339d = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(xg.g[] gVarArr, int i4, AtomicInteger atomicInteger, wg.h hVar, ag.c cVar) {
        super(2, cVar);
        this.f2340e = gVarArr;
        this.f2339d = i4;
        this.f2341f = atomicInteger;
        this.f2338c = hVar;
    }
}
