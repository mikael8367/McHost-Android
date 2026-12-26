package ve;

import cf.n5;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f34306c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(f fVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f34304a = i4;
        this.f34306c = fVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f34304a) {
            case 0:
                c cVar2 = new c(this.f34306c, cVar, 0);
                cVar2.f34305b = obj;
                return cVar2;
            default:
                c cVar3 = new c(this.f34306c, cVar, 1);
                cVar3.f34305b = obj;
                return cVar3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        a4.c cVar = (a4.c) obj;
        ag.c cVar2 = (ag.c) obj2;
        switch (this.f34304a) {
            case 0:
                c cVar3 = (c) create(cVar, cVar2);
                vf.r rVar = vf.r.f34459a;
                cVar3.invokeSuspend(rVar);
                return rVar;
            default:
                c cVar4 = (c) create(cVar, cVar2);
                vf.r rVar2 = vf.r.f34459a;
                cVar4.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Integer num;
        int i4 = this.f34304a;
        vf.r rVar = vf.r.f34459a;
        f fVar = this.f34306c;
        switch (i4) {
            case 0:
                a4.c cVar = (a4.c) this.f34305b;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                a4.f fVar2 = fVar.f34353i;
                String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                kotlin.jvm.internal.m.e(str, "format(...)");
                a4.f fVar3 = fVar.f34352h;
                String str2 = (String) cVar.c(fVar3);
                if (str2 == null) {
                    str2 = str;
                }
                int iIntValue = 0;
                if (str2.equals(str) && (num = (Integer) cVar.c(fVar2)) != null) {
                    iIntValue = num.intValue();
                }
                cVar.e(fVar3, str);
                cVar.e(fVar2, new Integer(iIntValue + 1));
                a4.f fVar4 = fVar.j;
                Integer num2 = (Integer) cVar.c(fVar4);
                int iIntValue2 = (num2 != null ? num2.intValue() : 50) + 1;
                if (iIntValue2 > 100) {
                    iIntValue2 = 100;
                }
                cVar.f(fVar4, new Integer(iIntValue2));
                break;
            default:
                a4.c cVar2 = (a4.c) this.f34305b;
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                cVar2.e(fVar.f34347c, "GUEST");
                cVar2.e(fVar.f34348d, "Guest");
                cVar2.e(fVar.f34349e, "");
                cVar2.e(fVar.f34350f, "");
                cVar2.e(fVar.f34351g, "");
                break;
        }
        return rVar;
    }
}
