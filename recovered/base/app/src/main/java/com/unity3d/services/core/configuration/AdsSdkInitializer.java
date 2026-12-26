package com.unity3d.services.core.configuration;

import ag.c;
import android.app.Application;
import android.content.Context;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.List;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l5.b;
import ug.c0;
import ug.e0;
import ug.p0;
import ug.y;
import ug.z;
import vf.r;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdsSdkInitializer implements b {
    private final y startupDispatcher;

    /* JADX INFO: renamed from: com.unity3d.services.core.configuration.AdsSdkInitializer$create$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.configuration.AdsSdkInitializer$create$2", f = "AdsSdkInitializer.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, c cVar) {
            super(2, cVar);
            this.$context = context;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass2(this.$context, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            ((OrientationRepository) ServiceProvider.INSTANCE.getRegistry().getService("", d0.a(OrientationRepository.class))).invoke();
            try {
                m.c(y9.a.a(this.$context));
            } catch (Throwable unused) {
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AdsSdkInitializer() {
        this(null, 1, null);
    }

    @Override // l5.b
    public /* bridge */ /* synthetic */ Object create(Context context) {
        m162create(context);
        return r.f34459a;
    }

    @Override // l5.b
    public List<Class<? extends b>> dependencies() {
        return t.f35060a;
    }

    public AdsSdkInitializer(y yVar, int i4, g gVar) {
        this((i4 & 1) != 0 ? p0.f33590a : yVar);
    }

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m162create(Context context) {
        m.f(context, "context");
        ClientProperties.setApplicationContext(context.getApplicationContext());
        if (context instanceof Application) {
            ClientProperties.setApplication((Application) context);
        } else if (context.getApplicationContext() instanceof Application) {
            Context applicationContext = context.getApplicationContext();
            m.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ClientProperties.setApplication((Application) applicationContext);
        }
        SdkProperties.setAppInitializationTimeSinceEpoch(System.currentTimeMillis());
        try {
        } catch (Throwable th2) {
            n5.i(th2);
        }
        e0.D(e0.F(e0.b(this.startupDispatcher), new AdsSdkInitializer$create$$inlined$CoroutineExceptionHandler$1(z.f33624a)), null, null, new AnonymousClass2(context, null), 3);
    }

    public AdsSdkInitializer(y startupDispatcher) {
        m.f(startupDispatcher, "startupDispatcher");
        this.startupDispatcher = startupDispatcher;
    }
}
