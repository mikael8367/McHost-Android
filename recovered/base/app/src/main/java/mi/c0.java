package mi;

import cf.ii;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends ii {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f28197f = Pattern.compile("[+-]?0+(\\.[+-]?0*)?([eE].*)?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f28198e;

    public c0(b0 b0Var) {
        this.f28198e = b0Var;
    }

    public static Long j0(String str, int i4, rh.m mVar) {
        try {
            return Long.valueOf(str, i4);
        } catch (NumberFormatException unused) {
            throw new w("Integer is too large", new x(mVar, 0));
        }
    }

    @Override // cf.ii
    public final Object B(ni.b bVar) {
        return j0(bVar.getText().replaceAll("_", ""), 10, bVar);
    }

    @Override // cf.ii
    public final Object E(ni.b bVar) {
        return Boolean.FALSE;
    }

    @Override // cf.ii
    public final Object F(ni.b bVar) {
        return j0(bVar.getText().substring(2).replaceAll("_", ""), 16, bVar);
    }

    @Override // cf.ii
    public final Object I(ni.b bVar) {
        ni.e eVar = (ni.e) bVar.c(ni.e.class);
        if (eVar == null) {
            return d.f28199a;
        }
        g gVar = new g(this.f28198e, new x(bVar, 0));
        p pVar = (p) gVar.z(eVar);
        e eVar2 = new e();
        HashMap map = gVar.f28206g;
        map.forEach(eVar2);
        map.clear();
        return pVar;
    }

    @Override // cf.ii
    public final Object L(ni.b bVar) {
        ni.d dVar = (ni.d) bVar.c(ni.d.class);
        i iVar = new i();
        dVar.getClass();
        return iVar.z(dVar);
    }

    @Override // cf.ii
    public final Object M(ni.b bVar) {
        ni.d dVar = (ni.d) bVar.c(ni.d.class);
        i iVar = new i();
        dVar.getClass();
        LocalDate localDate = (LocalDate) iVar.z(dVar);
        ni.h hVar = (ni.h) bVar.c(ni.h.class);
        j jVar = new j();
        hVar.getClass();
        return LocalDateTime.of(localDate, (LocalTime) jVar.z(hVar));
    }

    @Override // cf.ii
    public final Object N(ni.b bVar) {
        ni.h hVar = (ni.h) bVar.c(ni.h.class);
        j jVar = new j();
        hVar.getClass();
        return jVar.z(hVar);
    }

    @Override // cf.ii
    public final Object T(ni.g gVar) {
        return j0(gVar.getText().substring(2).replaceAll("_", ""), 8, gVar);
    }

    @Override // cf.ii
    public final Object U(ni.g gVar) {
        ni.d dVar = (ni.d) gVar.c(ni.d.class);
        i iVar = new i();
        dVar.getClass();
        LocalDate localDate = (LocalDate) iVar.z(dVar);
        ni.h hVar = (ni.h) gVar.c(ni.h.class);
        j jVar = new j();
        hVar.getClass();
        LocalTime localTime = (LocalTime) jVar.z(hVar);
        ni.i iVar2 = (ni.i) gVar.c(ni.i.class);
        d0 d0Var = new d0();
        d0Var.f28200e = 0;
        d0Var.f28201f = 0;
        iVar2.getClass();
        return OffsetDateTime.of(localDate, localTime, (ZoneOffset) d0Var.z(iVar2));
    }

    @Override // cf.ii
    public final Object W(ni.g gVar) {
        String strReplaceAll = gVar.getText().replaceAll("_", "");
        try {
            double d10 = Double.parseDouble(strReplaceAll);
            if (d10 == Double.POSITIVE_INFINITY || d10 == Double.NEGATIVE_INFINITY) {
                throw new w("Float is too large", new x(gVar, 0));
            }
            if (d10 == 0.0d && !f28197f.matcher(strReplaceAll).matches()) {
                throw new w("Float is too small", new x(gVar, 0));
            }
            return Double.valueOf(d10);
        } catch (NumberFormatException e10) {
            throw new w("Invalid floating point number: " + e10.getMessage(), new x(gVar, 0));
        }
    }

    @Override // cf.ii
    public final Object X(ni.g gVar) {
        return Double.valueOf(gVar.getText().startsWith("-") ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
    }

    @Override // cf.ii
    public final Object Y(ni.g gVar) {
        return Double.valueOf(Double.NaN);
    }

    @Override // cf.ii
    public final Object c0(ni.g gVar) {
        return ((StringBuilder) new b(this.f28198e, 2).c0(gVar)).toString();
    }

    @Override // cf.ii
    public final Object d0(ni.g gVar) {
        return Boolean.TRUE;
    }

    @Override // cf.ii
    public final Object i() {
        return null;
    }

    @Override // cf.ii
    public final Object u(ni.b bVar) {
        ni.c cVar = (ni.c) bVar.c(ni.c.class);
        return cVar == null ? c.f28196a : new b(this.f28198e, 0).z(cVar);
    }

    @Override // cf.ii
    public final Object y(ni.b bVar) {
        return j0(bVar.getText().substring(2).replaceAll("_", ""), 2, bVar);
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        return obj2;
    }
}
