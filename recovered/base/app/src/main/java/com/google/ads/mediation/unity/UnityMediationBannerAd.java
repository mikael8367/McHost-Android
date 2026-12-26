package com.google.ads.mediation.unity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.ArrayList;
import v7.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class UnityMediationBannerAd implements c8.i, BannerView.IListener {
    static final String ERROR_MSG_INITIALIZATION_FAILED_FOR_GAME_ID = "Unity Ads initialization failed for game ID '%s' with error message: %s";
    static final String ERROR_MSG_NO_MATCHING_AD_SIZE = "There is no matching Unity Ads ad size for Google ad size: ";
    private String bannerPlacementId;
    private String gameId;
    private c8.j mediationBannerAdCallback;
    private final c8.e mediationBannerAdLoadCallback;
    private final d unityAdsLoader;
    private final f unityBannerViewFactory;
    private g unityBannerViewWrapper;
    private final h unityInitializer;

    public UnityMediationBannerAd(c8.e eVar, h hVar, f fVar, d dVar) {
        this.mediationBannerAdLoadCallback = eVar;
        this.unityBannerViewFactory = fVar;
        this.unityInitializer = hVar;
        this.unityAdsLoader = dVar;
    }

    @Override // c8.i
    public View getView() {
        return this.unityBannerViewWrapper.f5854a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public void loadAd(c8.k kVar, a aVar) {
        p7.g gVar;
        UnityBannerSize unityBannerSize;
        boolean z2;
        ArrayList arrayList;
        float f10;
        Context context = kVar.f3070c;
        Bundle bundle = kVar.f3069b;
        p7.g gVar2 = kVar.f3072e;
        int i4 = gVar2.f29742a;
        this.gameId = bundle.getString(AndroidGetAdPlayerContext.KEY_GAME_ID);
        String string = bundle.getString("zoneId");
        this.bannerPlacementId = string;
        boolean zIsEmpty = TextUtils.isEmpty(this.gameId);
        String str = UnityMediationAdapter.ADAPTER_ERROR_DOMAIN;
        if (zIsEmpty || TextUtils.isEmpty(string)) {
            u8.m mVar = new u8.m(101, "Missing or invalid server parameters.", str, null, 4);
            Log.w(UnityMediationAdapter.TAG, mVar.toString());
            this.mediationBannerAdLoadCallback.h(mVar);
            return;
        }
        String str2 = kVar.f3068a;
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(p7.g.j);
        arrayList2.add(p7.g.f29739k);
        aVar.getClass();
        kotlin.jvm.internal.m.f(context, "context");
        if (gVar2.f29747f || gVar2.f29749h) {
            gVar = gVar2;
        } else {
            float f11 = context.getResources().getDisplayMetrics().density;
            int iB = -1;
            if (i4 != -3) {
                if (i4 != -1) {
                    a8.f fVar = v7.p.f34156g.f34157a;
                    iB = a8.f.b(context, i4);
                } else {
                    iB = context.getResources().getDisplayMetrics().widthPixels;
                }
            }
            gVar = new p7.g(Math.round(iB / f11), Math.round(gVar2.a(context) / f11));
        }
        ul ulVar = yl.f15256vg;
        wl wlVar = r.f34166e.f34169c;
        float fFloatValue = ((Float) wlVar.a(ulVar)).floatValue();
        float fFloatValue2 = ((Float) wlVar.a(yl.f15273wg)).floatValue();
        int iIntValue = ((Integer) wlVar.a(yl.f15134o9)).intValue();
        int iIntValue2 = ((Integer) wlVar.a(yl.f15152p9)).intValue();
        int size = arrayList2.size();
        int i10 = 0;
        p7.g gVar3 = null;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            context = context;
            p7.g gVar4 = (p7.g) obj;
            if (gVar4 != null) {
                int i11 = gVar.f29742a;
                z2 = zIsEmpty2;
                int i12 = gVar4.f29742a;
                arrayList = arrayList2;
                int i13 = gVar.f29743b;
                f10 = fFloatValue;
                int i14 = gVar4.f29743b;
                if ((i11 * f10) - i12 <= 1.0E-6f && i11 >= i12) {
                    if (gVar.f29749h) {
                        int i15 = gVar.f29750i;
                        if (iIntValue <= i12 && iIntValue2 <= i14 && i15 >= i14) {
                            if (gVar3 != null || gVar3.f29742a * gVar3.f29743b <= i12 * i14) {
                                fFloatValue = f10;
                                zIsEmpty2 = z2;
                                arrayList2 = arrayList;
                                gVar3 = gVar4;
                            }
                        }
                    } else if (gVar.f29747f) {
                        if (gVar.f29748g >= i14) {
                            if (gVar3 != null) {
                            }
                            fFloatValue = f10;
                            zIsEmpty2 = z2;
                            arrayList2 = arrayList;
                            gVar3 = gVar4;
                        }
                    } else if ((i13 * fFloatValue2) - i14 <= 1.0E-6f && i13 >= i14) {
                        if (gVar3 != null) {
                        }
                        fFloatValue = f10;
                        zIsEmpty2 = z2;
                        arrayList2 = arrayList;
                        gVar3 = gVar4;
                    }
                }
            } else {
                z2 = zIsEmpty2;
                arrayList = arrayList2;
                f10 = fFloatValue;
            }
            fFloatValue = f10;
            zIsEmpty2 = z2;
            arrayList2 = arrayList;
        }
        Context context2 = context;
        boolean z8 = zIsEmpty2;
        if (gVar3 != null) {
            unityBannerSize = new UnityBannerSize(gVar3.f29742a, gVar3.f29743b);
        } else {
            unityBannerSize = !z8 ? new UnityBannerSize(i4, gVar2.f29743b) : null;
        }
        if (unityBannerSize != null) {
            this.unityInitializer.a(context2, this.gameId, new l(this, context2, unityBannerSize, kVar, str2));
            return;
        }
        u8.m mVar2 = new u8.m(110, ERROR_MSG_NO_MATCHING_AD_SIZE + gVar2, str, null, 4);
        Log.w(UnityMediationAdapter.TAG, mVar2.toString());
        this.mediationBannerAdLoadCallback.h(mVar2);
    }

    @Override // com.unity3d.services.banners.BannerView.IListener
    public void onBannerClick(BannerView bannerView) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads banner ad was clicked for placement ID: ", bannerView.getPlacementId()));
        c8.j jVar = this.mediationBannerAdCallback;
        if (jVar == null) {
            return;
        }
        jVar.i();
        this.mediationBannerAdCallback.e();
    }

    @Override // com.unity3d.services.banners.BannerView.IListener
    public void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
        int i4;
        int i10 = b.f5850a[bannerErrorInfo.errorCode.ordinal()];
        if (i10 == 1) {
            i4 = 201;
        } else if (i10 == 2) {
            i4 = 202;
        } else if (i10 != 3) {
            i4 = i10 != 4 ? 200 : 204;
        } else {
            i4 = 203;
        }
        u8.m mVar = new u8.m(i4, bannerErrorInfo.errorMessage, "com.unity3d.ads", null, 4);
        Log.w(UnityMediationAdapter.TAG, mVar.toString());
        this.mediationBannerAdLoadCallback.h(mVar);
    }

    @Override // com.unity3d.services.banners.BannerView.IListener
    public void onBannerLeftApplication(BannerView bannerView) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads banner ad left application for placement ID: ", bannerView.getPlacementId()));
        c8.j jVar = this.mediationBannerAdCallback;
        if (jVar == null) {
            return;
        }
        jVar.a();
    }

    @Override // com.unity3d.services.banners.BannerView.IListener
    public void onBannerLoaded(BannerView bannerView) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads finished loading banner ad for placement ID: ", bannerView.getPlacementId()));
        this.mediationBannerAdCallback = (c8.j) this.mediationBannerAdLoadCallback.onSuccess(this);
    }

    @Override // com.unity3d.services.banners.BannerView.IListener
    public void onBannerShown(BannerView bannerView) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads banner ad was shown for placement ID: ", bannerView.getPlacementId()));
        c8.j jVar = this.mediationBannerAdCallback;
        if (jVar != null) {
            jVar.h();
        }
    }
}
