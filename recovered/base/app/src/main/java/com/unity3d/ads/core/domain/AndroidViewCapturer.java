package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import cf.hj;
import cf.n5;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.services.core.properties.ClientProperties;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidViewCapturer {
    private final CurrentActivityDataSource currentActivityDataSource;
    private final y mainDispatcher;
    private final int sdkInt;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2", f = "AndroidViewCapturer.kt", l = {90}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ View $view;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, ag.c cVar) {
            super(2, cVar);
            this.$view = view;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidViewCapturer.this.new AnonymousClass2(this.$view, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Window window;
            Activity currentActivity;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            if (AndroidViewCapturer.this.sdkInt < 26) {
                throw new IllegalStateException(("Screen capture requires API 26+ (got " + AndroidViewCapturer.this.sdkInt + ')').toString());
            }
            int width = this.$view.getWidth();
            int height = this.$view.getHeight();
            if (width <= 0 || height <= 0) {
                throw new IllegalStateException(("Target view not laid out yet (" + width + 'x' + height + ')').toString());
            }
            CurrentActivityDataSource currentActivityDataSource = AndroidViewCapturer.this.currentActivityDataSource;
            if (currentActivityDataSource == null || (currentActivity = currentActivityDataSource.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
                Activity activity = AndroidViewCapturer.this.activity(this.$view);
                window = activity != null ? activity.getWindow() : null;
                if (window == null) {
                    AndroidViewCapturer androidViewCapturer = AndroidViewCapturer.this;
                    View rootView = this.$view.getRootView();
                    m.e(rootView, "getRootView(...)");
                    Activity activity2 = androidViewCapturer.activity(rootView);
                    window = activity2 != null ? activity2.getWindow() : null;
                    if (window == null) {
                        Activity activity3 = ClientProperties.getActivity();
                        window = activity3 != null ? activity3.getWindow() : null;
                        if (window == null) {
                            throw new IllegalStateException("No window available to capture the ad view");
                        }
                    }
                }
            }
            int[] iArr = new int[2];
            this.$view.getLocationInWindow(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            Rect rect = new Rect(i10, i11, i10 + width, i11 + height);
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.L$0 = window;
            this.L$1 = rect;
            this.L$2 = bitmapCreateBitmap;
            this.label = 1;
            final ug.m mVar = new ug.m(1, hj.l(this));
            mVar.s();
            PixelCopy.request(window, rect, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2$2$1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i12) {
                    if (i12 == 0) {
                        mVar.resumeWith(bitmapCreateBitmap);
                    } else {
                        mVar.resumeWith(n5.i(new IllegalStateException(l.c.e(i12, "PixelCopy failed with result "))));
                    }
                }
            }, new Handler(Looper.getMainLooper()));
            Object objR = mVar.r();
            return objR == aVar ? aVar : objR;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidViewCapturer(y mainDispatcher, CurrentActivityDataSource currentActivityDataSource, int i4) {
        m.f(mainDispatcher, "mainDispatcher");
        this.mainDispatcher = mainDispatcher;
        this.currentActivityDataSource = currentActivityDataSource;
        this.sdkInt = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity activity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public final Object invoke(View view, ag.c cVar) {
        return e0.P(this.mainDispatcher, new AnonymousClass2(view, null), cVar);
    }

    public /* synthetic */ AndroidViewCapturer(y yVar, CurrentActivityDataSource currentActivityDataSource, int i4, int i10, kotlin.jvm.internal.g gVar) {
        this(yVar, (i10 & 2) != 0 ? null : currentActivityDataSource, (i10 & 4) != 0 ? Build.VERSION.SDK_INT : i4);
    }
}
