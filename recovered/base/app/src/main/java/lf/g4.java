package lf;

import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f26967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f26968b;

    static {
        a0 a0Var = new a0(qf.c.f(R.string.t_4c24b90a8b, "/op <player>"), qf.c.f(R.string.t_8bf79fac46, "Give a player operator permissions."), "/op ");
        a0 a0Var2 = new a0(qf.c.f(R.string.t_51ed5a67a0, "/deop <player>"), qf.c.f(R.string.t_87a35ab896, "Remove operator permissions from a player."), "/deop ");
        a0 a0Var3 = new a0(qf.c.f(R.string.t_8d073ff7d9, "/whitelist add <player>"), qf.c.f(R.string.t_5002a3f507, "Allow a player to join a whitelisted server."), qf.c.f(R.string.t_6360df8cf3, "/whitelist add "));
        a0 a0Var4 = new a0(qf.c.f(R.string.t_31171e2921, "/whitelist remove <player>"), qf.c.f(R.string.t_0102bbcb80, "Remove a player from the whitelist."), qf.c.f(R.string.t_3b16f661c5, "/whitelist remove "));
        a0 a0Var5 = new a0(qf.c.f(R.string.t_917d3b678e, "/ban <player>"), qf.c.f(R.string.t_ba751e8249, "Ban a player from the server."), "/ban ");
        a0 a0Var6 = new a0(qf.c.f(R.string.t_734e3c2cbc, "/pardon <player>"), qf.c.f(R.string.t_27e384e63d, "Unban a player."), "/pardon ");
        a0 a0Var7 = new a0(qf.c.f(R.string.t_262b3a4bd4, "/kick <player>"), qf.c.f(R.string.t_7732ac12ad, "Kick a player from the server."), "/kick ");
        a0 a0Var8 = new a0(qf.c.f(R.string.t_e19b9ad702, "/gamemode creative <player>"), qf.c.f(R.string.t_c4f48407a9, "Switch a player to Creative mode."), qf.c.f(R.string.t_427ded7a80, "/gamemode creative "));
        a0 a0Var9 = new a0(qf.c.f(R.string.t_d477751005, "/gamemode survival <player>"), qf.c.f(R.string.t_1a8021e527, "Switch a player to Survival mode."), qf.c.f(R.string.t_c411f3331d, "/gamemode survival "));
        a0 a0Var10 = new a0(qf.c.f(R.string.t_fee97cf1c5, "/tp <player> <target>"), qf.c.f(R.string.t_2eabf403f1, "Teleport one player to another."), "/tp ");
        String strF = qf.c.f(R.string.t_a4f4c770e1, "/time set day");
        a0 a0Var11 = new a0(strF, qf.c.f(R.string.t_2aea5eaca5, "Set the world time to day."), strF);
        String strF2 = qf.c.f(R.string.t_0fa072b25f, "/weather clear");
        f26967a = th.F(a0Var, a0Var2, a0Var3, a0Var4, a0Var5, a0Var6, a0Var7, a0Var8, a0Var9, a0Var10, a0Var11, new a0(strF2, qf.c.f(R.string.t_a6f78f903c, "Clear the weather."), strF2), new a0("/save-all", qf.c.f(R.string.t_2e83b2d686, "Save the world immediately."), "/save-all"), new a0("/list", qf.c.f(R.string.t_e951c49776, "Show connected players."), "/list"), new a0("/stop", qf.c.f(R.string.t_b5fc39b080, "Stop the server safely."), "/stop"));
        f26968b = new sg.i("^\\[\\d{1,2}:\\d{2}:\\d{2} (\\w+)]:\\s?");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 l0.t0
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void a(java.util.List r73, final boolean r74, kg.a r75, kg.c r76, l0.o r77, int r78) {
        /*
            Method dump skipped, instruction units count: 2802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.g4.a(java.util.List, boolean, kg.a, kg.c, l0.o, int):void");
    }

    public static final void b(gf.l2 serverViewModel, l0.o oVar, int i4) {
        kotlin.jvm.internal.m.f(serverViewModel, "serverViewModel");
        oVar.X(-2061491766);
        if ((((oVar.i(serverViewModel) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            l0.t0 t0VarY = l0.p.y(serverViewModel.H, oVar);
            l0.t0 t0VarY2 = l0.p.y(serverViewModel.D, oVar);
            boolean z2 = ((xe.i) t0VarY2.getValue()) == xe.i.f35982c || ((xe.i) t0VarY2.getValue()) == xe.i.f35981b;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.f28724a, d1.h0.f19312a), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            List list = (List) t0VarY.getValue();
            oVar.W(5004770);
            boolean zI = oVar.i(serverViewModel);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (zI || objM == o0Var) {
                objM = new gf.s2(serverViewModel, 25);
                oVar.i0(objM);
            }
            kg.a aVar = (kg.a) objM;
            oVar.s(false);
            oVar.W(5004770);
            boolean zI2 = oVar.i(serverViewModel);
            Object objM2 = oVar.M();
            if (zI2 || objM2 == o0Var) {
                objM2 = new gf.x0(serverViewModel, 3);
                oVar.i0(objM2);
            }
            oVar.s(false);
            a(list, z2, aVar, (kg.c) objM2, oVar, 0);
            l.c.w(oVar, false, true, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new gf.y0(serverViewModel, i4, 11);
        }
    }
}
