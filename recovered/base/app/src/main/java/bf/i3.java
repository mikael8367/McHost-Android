package bf;

import cf.fe;
import cf.gc;
import cf.hf;
import cf.l5;
import cf.n5;
import cf.q7;
import cf.r8;
import cf.z6;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.Serializable;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;
import qf.o4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends cg.i implements kg.c {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2491a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f2494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(ag.c cVar, g2 g2Var, g3 g3Var, p3 p3Var, String str) {
        super(1, cVar);
        this.f2495e = g2Var;
        this.f2494d = str;
        this.f2496f = g3Var;
        this.C = p3Var;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2491a) {
            case 0:
                return new i3(cVar, (g2) this.f2495e, (g3) this.f2496f, (p3) this.C, (String) this.f2494d);
            case 1:
                return new i3((File) this.f2494d, (cf.v2) this.f2495e, (cf.w2) this.f2496f, (kg.h) this.C, this.f2493c, cVar);
            case 2:
                return new i3((q7) this.f2495e, (r8) this.f2496f, (File) this.C, this.f2493c, (String) this.f2494d, cVar);
            default:
                return new i3((kotlin.jvm.internal.c0) this.f2495e, (o4) this.f2496f, (qf.b1) this.C, this.f2493c, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2491a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((i3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        Object objB;
        kotlin.jvm.internal.c0 c0Var;
        int i4 = this.f2491a;
        int i10 = 0;
        ag.c cVar = null;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f2496f;
        Object obj3 = this.f2495e;
        Object obj4 = this.C;
        switch (i4) {
            case 0:
                g3 g3Var = (g3) obj2;
                p3 p3Var = (p3) obj4;
                g2 g2Var = (g2) obj3;
                String text = (String) this.f2494d;
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f2492b;
                if (i11 == 0) {
                    n5.y(obj);
                    if (g2Var == g2.f2453e) {
                        kotlin.jvm.internal.m.f(text, "text");
                        if (!sg.k.s0(text)) {
                            byte[] bytes = text.getBytes(sg.a.f32172a);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            if (bytes.length <= 2048) {
                                while (i10 < text.length()) {
                                    char cCharAt = text.charAt(i10);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != 0) {
                                        i10++;
                                    }
                                }
                            }
                        }
                        throw new b1("INVALID_CONSOLE_COMMAND");
                    }
                    string = UUID.randomUUID().toString();
                    kotlin.jvm.internal.m.e(string, "toString(...)");
                    JSONObject jSONObjectPut = new JSONObject().put("serverId", g3Var.f2455a).put("commandId", string).put(HandleInvocationsFromAdViewer.KEY_ACTION, g2Var.name());
                    if (text.length() > 0) {
                        jSONObjectPut.put("text", text);
                    }
                    q0 q0Var = p3Var.f2648a.f2367b;
                    kotlin.jvm.internal.m.c(jSONObjectPut);
                    this.f2493c = string;
                    this.f2492b = 1;
                    if (q0Var.a("command", jSONObjectPut, this) != aVar) {
                    }
                    return aVar;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                string = this.f2493c;
                n5.y(obj);
                String str = string;
                xg.h1 h1Var = p3Var.f2660n;
                Set set = i.f2480a;
                h1Var.j(i.b(g2Var, "QUEUED", ""));
                af.u1 u1Var = new af.u1((ag.c) null, g2Var, g3Var, (p3) obj4, str);
                this.f2493c = null;
                this.f2492b = 2;
                if (ug.e0.Q(660000L, u1Var, this) != aVar) {
                    return rVar;
                }
                return aVar;
            case 1:
                File file = (File) this.f2494d;
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f2492b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                file.delete();
                cf.r2 r2Var = new cf.r2((kg.h) obj4, this.f2493c, cVar, i10);
                this.f2492b = 1;
                return ((cf.v2) obj3).f5057b.a((cf.w2) obj2, file, r2Var, this) == aVar2 ? aVar2 : rVar;
            case 2:
                r8 r8Var = (r8) obj2;
                z6 z6Var = r8Var.f4753b;
                bg.a aVar3 = bg.a.f2840a;
                int i13 = this.f2492b;
                int i14 = 3;
                if (i13 != 0) {
                    if (i13 == 1 || i13 == 2) {
                        n5.y(obj);
                        return rVar;
                    }
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                int iOrdinal = ((q7) obj3).ordinal();
                if (iOrdinal == 2) {
                    String str2 = this.f2493c;
                    String str3 = (String) this.f2494d;
                    cf.h2 h2Var = new cf.h2(i14, cVar, i14);
                    this.f2492b = 1;
                    if (new fe(z6Var).d((File) obj4, str2, str3, h2Var, this) != aVar3) {
                        return rVar;
                    }
                } else if (iOrdinal != 3) {
                    String str4 = this.f2493c;
                    String str5 = (String) this.f2494d;
                    this.f2492b = 3;
                    bh.e eVar = ug.p0.f33590a;
                    Object objP = ug.e0.P(bh.d.f2868b, new gc(new k9.e(r8Var.f4752a, z6Var, new l5()), (q7) obj3, str4, str5, false, (File) obj4, null), this);
                    if (objP != aVar3) {
                        return objP;
                    }
                } else {
                    String str6 = this.f2493c;
                    String str7 = (String) this.f2494d;
                    cf.h2 h2Var2 = new cf.h2(i14, cVar, 4);
                    this.f2492b = 2;
                    if (new hf(z6Var).a((File) obj4, str6, str7, h2Var2, this) != aVar3) {
                        return rVar;
                    }
                }
                return aVar3;
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i15 = this.f2492b;
                if (i15 == 0) {
                    n5.y(obj);
                    kotlin.jvm.internal.c0 c0Var2 = (kotlin.jvm.internal.c0) obj3;
                    qf.n5 n5Var = ((o4) obj2).f30881b;
                    String str8 = ((qf.b1) obj4).f30528a;
                    String str9 = this.f2493c;
                    this.f2494d = c0Var2;
                    this.f2492b = 1;
                    objB = n5Var.b(str8, str9, this);
                    if (objB == aVar4) {
                        return aVar4;
                    }
                    c0Var = c0Var2;
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0Var = (kotlin.jvm.internal.c0) this.f2494d;
                    n5.y(obj);
                    objB = obj;
                }
                c0Var.f26126a = objB;
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(q7 q7Var, r8 r8Var, File file, String str, String str2, ag.c cVar) {
        super(1, cVar);
        this.f2495e = q7Var;
        this.f2496f = r8Var;
        this.C = file;
        this.f2493c = str;
        this.f2494d = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(File file, cf.v2 v2Var, cf.w2 w2Var, kg.h hVar, String str, ag.c cVar) {
        super(1, cVar);
        this.f2494d = file;
        this.f2495e = v2Var;
        this.f2496f = w2Var;
        this.C = hVar;
        this.f2493c = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(kotlin.jvm.internal.c0 c0Var, o4 o4Var, qf.b1 b1Var, String str, ag.c cVar) {
        super(1, cVar);
        this.f2495e = c0Var;
        this.f2496f = o4Var;
        this.C = b1Var;
        this.f2493c = str;
    }
}
