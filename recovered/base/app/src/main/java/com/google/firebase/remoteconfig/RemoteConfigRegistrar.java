package com.google.firebase.remoteconfig;

import android.content.Context;
import bb.c;
import bb.k;
import bb.u;
import cc.d;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import ic.m;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import ra.e;
import ta.a;
import va.b;
import yc.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static j lambda$getComponents$0(u uVar, c cVar) {
        sa.c cVar2;
        Context context = (Context) cVar.a(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) cVar.d(uVar);
        e eVar = (e) cVar.a(e.class);
        d dVar = (d) cVar.a(d.class);
        a aVar = (a) cVar.a(a.class);
        synchronized (aVar) {
            try {
                if (!aVar.f32881a.containsKey("frc")) {
                    aVar.f32881a.put("frc", new sa.c(aVar.f32882b));
                }
                cVar2 = (sa.c) aVar.f32881a.get("frc");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new j(context, scheduledExecutorService, eVar, dVar, cVar2, cVar.c(b.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        u uVar = new u(xa.b.class, ScheduledExecutorService.class);
        bb.a aVar = new bb.a(j.class, new Class[]{bd.a.class});
        aVar.f2227a = LIBRARY_NAME;
        aVar.a(k.c(Context.class));
        aVar.a(new k(uVar, 1, 0));
        aVar.a(k.c(e.class));
        aVar.a(k.c(d.class));
        aVar.a(k.c(a.class));
        aVar.a(k.a(b.class));
        aVar.C = new m(uVar, 2);
        aVar.c(2);
        return Arrays.asList(aVar.b(), l3.s(LIBRARY_NAME, "23.1.0"));
    }
}
