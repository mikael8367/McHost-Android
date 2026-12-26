package com.unity3d.ads.core.domain;

import android.app.Activity;
import bb.m;
import cf.n5;
import cf.sj;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.FocusState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.d0;
import ug.a0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleFocusCounters {
    private final a0 coroutineExceptionHandler;
    private final y defaultDispatcher;
    private final FocusRepository focusRepository;
    private final ConcurrentHashMap<String, tg.f> focusTimesPerActivity;
    private final AndroidGetIsAdActivity isAdActivity;
    private volatile String latestKnownActivityResumed;
    private final Logger logger;
    private final q0 previousFocusState;
    private final SessionRepository sessionRepository;
    private final tg.h timeSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1", f = "AndroidHandleFocusCounters.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends cg.i implements kg.e {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass1 anonymousClass1 = AndroidHandleFocusCounters.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kg.e
        public final Object invoke(FocusState focusState, ag.c cVar) {
            return ((AnonymousClass1) create(focusState, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            String strB;
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            FocusState focusState = (FocusState) this.L$0;
            AndroidHandleFocusCounters.this.onFocusStateChange(focusState);
            Activity activity = focusState.getActivity().get();
            if (activity == null || (strB = d0.a(activity.getClass()).b()) == null) {
                strB = "unknown_activity_name";
            }
            boolean zInvoke = AndroidHandleFocusCounters.this.isAdActivity.invoke(strB);
            r rVar = r.f34459a;
            if (!zInvoke) {
                return rVar;
            }
            AndroidHandleFocusCounters.this.sessionRepository.incrementGlobalAdsFocusChangeCount();
            if (focusState instanceof FocusState.Focused) {
                AndroidHandleFocusCounters.this.onResume(strB);
                return rVar;
            }
            if (!(focusState instanceof FocusState.Unfocused)) {
                throw new m(false);
            }
            AndroidHandleFocusCounters.this.onPause(strB);
            return rVar;
        }
    }

    public AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity isAdActivity, y defaultDispatcher, Logger logger, tg.h timeSource) {
        kotlin.jvm.internal.m.f(sessionRepository, "sessionRepository");
        kotlin.jvm.internal.m.f(focusRepository, "focusRepository");
        kotlin.jvm.internal.m.f(isAdActivity, "isAdActivity");
        kotlin.jvm.internal.m.f(defaultDispatcher, "defaultDispatcher");
        kotlin.jvm.internal.m.f(logger, "logger");
        kotlin.jvm.internal.m.f(timeSource, "timeSource");
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.isAdActivity = isAdActivity;
        this.defaultDispatcher = defaultDispatcher;
        this.logger = logger;
        this.timeSource = timeSource;
        this.focusTimesPerActivity = new ConcurrentHashMap<>();
        this.previousFocusState = k.c(null);
        this.coroutineExceptionHandler = new AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1(z.f33624a, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFocusStateChange(FocusState focusState) {
        h1 h1Var;
        Object value;
        FocusState focusState2;
        q0 q0Var = this.previousFocusState;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            focusState2 = (FocusState) value;
        } while (!h1Var.i(value, focusState));
        if (focusState2 == null || focusState.getClass() == focusState2.getClass()) {
            return;
        }
        this.sessionRepository.incrementFocusChangeCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPause(String str) {
        String str2 = this.latestKnownActivityResumed;
        if (str2 == null || str2.equals(str)) {
            tg.f fVarRemove = this.focusTimesPerActivity.remove(str);
            if (fVarRemove == null) {
                fVarRemove = this.timeSource.a();
            }
            this.sessionRepository.addTimeToGlobalAdsFocusTime((int) tg.a.d(tg.f.b(fVarRemove.f33014a)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onResume(String str) {
        this.latestKnownActivityResumed = str;
        this.focusTimesPerActivity.put(str, this.timeSource.a());
    }

    public final String getLatestKnownActivityResumed() {
        return this.latestKnownActivityResumed;
    }

    public final void invoke() {
        k.s(new androidx.room.m(6, this.focusRepository.getFocusState(), new AnonymousClass1(null)), e0.b(sj.q(e0.e(), this.defaultDispatcher).plus(this.coroutineExceptionHandler)));
    }

    public final void setLatestKnownActivityResumed(String str) {
        this.latestKnownActivityResumed = str;
    }

    public /* synthetic */ AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity androidGetIsAdActivity, y yVar, Logger logger, tg.h hVar, int i4, kotlin.jvm.internal.g gVar) {
        this(sessionRepository, focusRepository, androidGetIsAdActivity, yVar, logger, (i4 & 32) != 0 ? tg.g.f33015b : hVar);
    }

    public static /* synthetic */ void getLatestKnownActivityResumed$annotations() {
    }
}
