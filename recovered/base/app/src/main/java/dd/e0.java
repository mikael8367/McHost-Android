package dd;

import android.content.Context;
import android.os.Process;
import cf.j5;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf.k f19562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f19564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf.k f19565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19566f;

    public e0(Context appContext, l1 uuidGenerator) {
        kotlin.jvm.internal.m.f(appContext, "appContext");
        kotlin.jvm.internal.m.f(uuidGenerator, "uuidGenerator");
        this.f19561a = appContext;
        final int i4 = 0;
        this.f19562b = j5.z(new kg.a(this) { // from class: dd.d0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e0 f19553b;

            {
                this.f19553b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return ((f0) this.f19553b.f19565e.getValue()).f19577a;
                    default:
                        return t.b(this.f19553b.f19561a);
                }
            }
        });
        this.f19563c = Process.myPid();
        this.f19564d = j5.z(new af.y(uuidGenerator, 20));
        final int i10 = 1;
        this.f19565e = j5.z(new kg.a(this) { // from class: dd.d0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e0 f19553b;

            {
                this.f19553b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return ((f0) this.f19553b.f19565e.getValue()).f19577a;
                    default:
                        return t.b(this.f19553b.f19561a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.f19562b.getValue();
    }

    public final Map b(Map map) {
        vf.k kVar = this.f19564d;
        if (map == null) {
            return wf.a0.k0(new vf.g(a(), new c0(Process.myPid(), (String) kVar.getValue())));
        }
        LinkedHashMap linkedHashMapZ0 = wf.z.z0(map);
        linkedHashMapZ0.put(a(), new c0(Process.myPid(), (String) kVar.getValue()));
        return wf.z.y0(linkedHashMapZ0);
    }
}
