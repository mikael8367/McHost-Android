package com.unity3d.ads.core.data.datasource;

import ag.c;
import android.database.ContentObserver;
import android.provider.Settings;
import cf.n5;
import cf.sj;
import cg.e;
import cg.i;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.y;
import vf.r;
import wg.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1", f = "AndroidDynamicDeviceInfoDataSource.kt", l = {642}, m = "invokeSuspend")
public final class AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 extends i implements kg.e {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidDynamicDeviceInfoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, c cVar) {
        super(2, cVar);
        this.this$0 = androidDynamicDeviceInfoDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r invokeSuspend$lambda$0(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1) {
        androidDynamicDeviceInfoDataSource.getContext().getContentResolver().unregisterContentObserver(androidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1);
        return r.f34459a;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1 = new AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(this.this$0, cVar);
        androidDynamicDeviceInfoDataSource$volumeSettingsChange$1.L$0 = obj;
        return androidDynamicDeviceInfoDataSource$volumeSettingsChange$1;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            final u uVar = (u) this.L$0;
            final y yVar = new y();
            double streamVolume = this.this$0.getStreamVolume(3);
            yVar.f26133a = streamVolume;
            sj.w(uVar, new VolumeSettingsChange.VolumeChange(streamVolume));
            final a0 a0Var = new a0();
            int ringerMode = this.this$0.getRingerMode();
            a0Var.f26120a = ringerMode;
            sj.w(uVar, new VolumeSettingsChange.MuteChange(ringerMode == 0));
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource = this.this$0;
            ContentObserver contentObserver = new ContentObserver() { // from class: com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z2) {
                    super.onChange(z2);
                    double streamVolume2 = androidDynamicDeviceInfoDataSource.getStreamVolume(3);
                    y yVar2 = yVar;
                    if (streamVolume2 != yVar2.f26133a) {
                        yVar2.f26133a = streamVolume2;
                        sj.w(uVar, new VolumeSettingsChange.VolumeChange(streamVolume2));
                    }
                    int ringerMode2 = androidDynamicDeviceInfoDataSource.getRingerMode();
                    a0 a0Var2 = a0Var;
                    if (ringerMode2 != a0Var2.f26120a) {
                        a0Var2.f26120a = ringerMode2;
                        sj.w(uVar, new VolumeSettingsChange.MuteChange(ringerMode2 == 0));
                    }
                }
            };
            this.this$0.getContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, contentObserver);
            a aVar2 = new a(0, this.this$0, contentObserver);
            this.label = 1;
            if (d9.a.d(uVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(u uVar, c cVar) {
        return ((AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1) create(uVar, cVar)).invokeSuspend(r.f34459a);
    }
}
