package com.unity3d.ads.core.domain.exposure;

import ag.c;
import ag.j;
import android.util.Base64;
import bg.a;
import cf.hj;
import cf.n5;
import cf.th;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.model.OnWebRequestComplete;
import com.unity3d.ads.adplayer.model.OnWebRequestFailed;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.model.AdRefreshStateKt;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetIsFileCache;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.SendAdViewerRequest;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.utils.ContinuationFromCallback;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.api.Storage;
import com.unity3d.services.core.network.mapper.HttpResponseHeaderToJSONArrayKt;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import gatewayprotocol.v1.AdDataRefreshResponseOuterClass;
import gatewayprotocol.v1.AdViewerResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiKt;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.CampaignKt;
import gatewayprotocol.v1.CampaignStateOuterClass;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import gatewayprotocol.v1.PrivacyUpdateResponseOuterClass;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vf.g;
import vf.r;
import wf.l;
import wf.z;
import xf.e;
import xg.h1;
import xg.k;
import xg.p0;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonAdViewerExposedFunctionsKt {

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C00831 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ CacheFile $cacheFile;
        final /* synthetic */ SessionRepository $sessionRepository;

        public C00831(SessionRepository sessionRepository, CacheFile cacheFile, AdObject adObject) {
            this.$sessionRepository = sessionRepository;
            this.$cacheFile = cacheFile;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) throws JSONException {
            CommonAdViewerExposedFunctionsKt$download$1$invoke$1 commonAdViewerExposedFunctionsKt$download$1$invoke$1;
            boolean disableCustomScheme;
            String str;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$download$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$download$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$download$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$download$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$download$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$download$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$download$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$download$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$download$1$invoke$1(this, cVar);
            }
            CommonAdViewerExposedFunctionsKt$download$1$invoke$1 commonAdViewerExposedFunctionsKt$download$1$invoke$2 = commonAdViewerExposedFunctionsKt$download$1$invoke$1;
            Object objInvoke$default = commonAdViewerExposedFunctionsKt$download$1$invoke$2.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$download$1$invoke$2.label;
            if (i10 == 0) {
                n5.y(objInvoke$default);
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("url");
                JSONArray jSONArray = (JSONArray) l.L(objArr, 2);
                int iOptInt = jSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
                disableCustomScheme = this.$sessionRepository.getFeatureFlags().getDisableCustomScheme();
                CacheFile cacheFile = this.$cacheFile;
                m.c(string);
                AdObject adObject = this.$adObject;
                commonAdViewerExposedFunctionsKt$download$1$invoke$2.L$0 = string;
                commonAdViewerExposedFunctionsKt$download$1$invoke$2.Z$0 = disableCustomScheme;
                commonAdViewerExposedFunctionsKt$download$1$invoke$2.label = 1;
                objInvoke$default = CacheFile.DefaultImpls.invoke$default(cacheFile, string, adObject, jSONArray, iOptInt, 0, null, commonAdViewerExposedFunctionsKt$download$1$invoke$2, 48, null);
                if (objInvoke$default == aVar) {
                    return aVar;
                }
                str = string;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                disableCustomScheme = commonAdViewerExposedFunctionsKt$download$1$invoke$2.Z$0;
                str = (String) commonAdViewerExposedFunctionsKt$download$1$invoke$2.L$0;
                n5.y(objInvoke$default);
            }
            CacheResult cacheResult = (CacheResult) objInvoke$default;
            if (!(cacheResult instanceof CacheResult.Success)) {
                if (cacheResult instanceof CacheResult.Failure) {
                    throw new IllegalStateException(((CacheResult.Failure) cacheResult).getError().name().toString());
                }
                throw new bb.m(false);
            }
            if (disableCustomScheme) {
                return str;
            }
            return "unity-ads-cache://unity.ads.cache/" + ((CacheResult.Success) cacheResult).getCachedFile().getName();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getPrivacy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C00921 implements ExposedFunction {
        final /* synthetic */ SessionRepository $sessionRepository;

        public C00921(SessionRepository sessionRepository) {
            this.$sessionRepository = sessionRepository;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1 commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1(this, cVar);
            }
            Object privacy = commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(privacy);
                SessionRepository sessionRepository = this.$sessionRepository;
                commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1.label = 1;
                privacy = sessionRepository.getPrivacy(commonAdViewerExposedFunctionsKt$getPrivacy$1$invoke$1);
                if (privacy == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(privacy);
            }
            return ProtobufExtensionsKt.toBase64$default((ByteString) privacy, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C00931 implements ExposedFunction {
        final /* synthetic */ SessionRepository $sessionRepository;

        public C00931(SessionRepository sessionRepository) {
            this.$sessionRepository = sessionRepository;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1 commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1(this, cVar);
            }
            Object privacyFsm = commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(privacyFsm);
                SessionRepository sessionRepository = this.$sessionRepository;
                commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1.label = 1;
                privacyFsm = sessionRepository.getPrivacyFsm(commonAdViewerExposedFunctionsKt$getPrivacyFsm$1$invoke$1);
                if (privacyFsm == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(privacyFsm);
            }
            return ProtobufExtensionsKt.toBase64$default((ByteString) privacyFsm, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01051 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ LoadOfferwallAd $loadOfferwallAd;

        public C01051(AdObject adObject, LoadOfferwallAd loadOfferwallAd) {
            this.$adObject = adObject;
            this.$loadOfferwallAd = loadOfferwallAd;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1 commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                String strOptString = ((JSONObject) obj2).optString(HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME);
                this.$adObject.setOfferwallAd(true);
                this.$adObject.setOfferwallPlacementName(strOptString);
                LoadOfferwallAd loadOfferwallAd = this.$loadOfferwallAd;
                m.c(strOptString);
                commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1.label = 1;
                if (loadOfferwallAd.invoke(strOptString, commonAdViewerExposedFunctionsKt$loadOfferwallAd$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$omFinishSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01071 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ OmFinishSession $omFinishSession;

        public C01071(OmFinishSession omFinishSession, AdObject adObject) {
            this.$omFinishSession = omFinishSession;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1 commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                OmFinishSession omFinishSession = this.$omFinishSession;
                AdObject adObject = this.$adObject;
                commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1.label = 1;
                if (omFinishSession.invoke(adObject, commonAdViewerExposedFunctionsKt$omFinishSession$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$omGetData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01081 implements ExposedFunction {
        final /* synthetic */ GetOmData $getOmData;

        public C01081(GetOmData getOmData) {
            this.$getOmData = getOmData;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$omGetData$1$invoke$1 commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$omGetData$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$omGetData$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omGetData$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omGetData$1$invoke$1(this, cVar);
            }
            Object objInvoke = commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(objInvoke);
                GetOmData getOmData = this.$getOmData;
                commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1.label = 1;
                objInvoke = getOmData.invoke(commonAdViewerExposedFunctionsKt$omGetData$1$invoke$1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objInvoke);
            }
            OMData oMData = (OMData) objInvoke;
            e eVar = new e();
            eVar.put("version", oMData.getVersion());
            eVar.put(HandleInvocationsFromAdViewer.KEY_OM_PARTNER, oMData.getPartnerName());
            eVar.put(HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, oMData.getPartnerVersion());
            return eVar.c();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$omImpression$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01091 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ OmImpressionOccurred $omImpressionOccurred;

        public C01091(OmImpressionOccurred omImpressionOccurred, AdObject adObject) {
            this.$omImpressionOccurred = omImpressionOccurred;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$omImpression$1$invoke$1 commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$omImpression$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$omImpression$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omImpression$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omImpression$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                OmImpressionOccurred omImpressionOccurred = this.$omImpressionOccurred;
                AdObject adObject = this.$adObject;
                commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1.label = 1;
                if (omImpressionOccurred.invoke(adObject, zBooleanValue, commonAdViewerExposedFunctionsKt$omImpression$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$omStartSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01101 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ AndroidOmInteraction $omStartSession;

        public C01101(AndroidOmInteraction androidOmInteraction, AdObject adObject) {
            this.$omStartSession = androidOmInteraction;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1 commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                AndroidOmInteraction androidOmInteraction = this.$omStartSession;
                AdObject adObject = this.$adObject;
                commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1.label = 1;
                if (androidOmInteraction.invoke(adObject, (JSONObject) obj2, commonAdViewerExposedFunctionsKt$omStartSession$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01131 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ Refresh $refresh;

        public C01131(Refresh refresh, AdObject adObject) {
            this.$refresh = refresh;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1;
            ByteString byteStringFromBase64$default;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1(this, cVar);
            }
            Object objInvoke = commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(objInvoke);
                if (objArr.length == 0) {
                    byteStringFromBase64$default = ByteString.EMPTY;
                } else {
                    Object obj = objArr[0];
                    m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    String strOptString = ((JSONObject) obj).optString(HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN);
                    m.c(strOptString);
                    byteStringFromBase64$default = ProtobufExtensionsKt.fromBase64$default(strOptString, false, 1, null);
                }
                Refresh refresh = this.$refresh;
                m.c(byteStringFromBase64$default);
                ByteString opportunityId = this.$adObject.getOpportunityId();
                commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1.label = 1;
                objInvoke = refresh.invoke(byteStringFromBase64$default, opportunityId, commonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objInvoke);
            }
            AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
            if (adDataRefreshResponse.hasError()) {
                throw new IllegalArgumentException("Refresh failed");
            }
            e eVar = new e();
            ByteString adData = adDataRefreshResponse.getAdData();
            m.e(adData, "getAdData(...)");
            eVar.put(HandleInvocationsFromAdViewer.KEY_AD_DATA, ProtobufExtensionsKt.toBase64$default(adData, false, 1, null));
            ByteString adDataRefreshToken = adDataRefreshResponse.getAdDataRefreshToken();
            m.e(adDataRefreshToken, "getAdDataRefreshToken(...)");
            eVar.put(HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null));
            ByteString trackingToken = adDataRefreshResponse.getTrackingToken();
            m.e(trackingToken, "getTrackingToken(...)");
            eVar.put(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(trackingToken, false, 1, null));
            return eVar.c();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01141 implements ExposedFunction {
        final /* synthetic */ ExecuteAdViewerRequest $executeAdViewerRequest;
        final /* synthetic */ RequestType $type;

        public C01141(ExecuteAdViewerRequest executeAdViewerRequest, RequestType requestType) {
            this.$executeAdViewerRequest = executeAdViewerRequest;
            this.$type = requestType;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$request$1$invoke$1 commonAdViewerExposedFunctionsKt$request$1$invoke$1;
            String str;
            Exception e10;
            String str2;
            String message;
            String str3;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$request$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$request$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$request$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$request$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$request$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$request$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$request$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$request$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$request$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$request$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$request$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                Object objI = l.I(objArr);
                m.d(objI, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objI;
                String str5 = (String) l.L(objArr, 1);
                try {
                    ExecuteAdViewerRequest executeAdViewerRequest = this.$executeAdViewerRequest;
                    RequestType requestType = this.$type;
                    commonAdViewerExposedFunctionsKt$request$1$invoke$1.L$0 = str4;
                    commonAdViewerExposedFunctionsKt$request$1$invoke$1.L$1 = str5;
                    commonAdViewerExposedFunctionsKt$request$1$invoke$1.label = 1;
                    Object objInvoke = executeAdViewerRequest.invoke(requestType, objArr, commonAdViewerExposedFunctionsKt$request$1$invoke$1);
                    if (objInvoke == aVar) {
                        return aVar;
                    }
                    str = str4;
                    obj = objInvoke;
                    str2 = str5;
                } catch (Exception e11) {
                    str = str4;
                    e10 = e11;
                    str2 = str5;
                    message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    return new OnWebRequestFailed(th.F(str, str2, message));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) commonAdViewerExposedFunctionsKt$request$1$invoke$1.L$1;
                str = (String) commonAdViewerExposedFunctionsKt$request$1$invoke$1.L$0;
                try {
                    n5.y(obj);
                } catch (Exception e12) {
                    e10 = e12;
                    message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    return new OnWebRequestFailed(th.F(str, str2, message));
                }
            }
            HttpResponse httpResponse = (HttpResponse) obj;
            Object body = httpResponse.getBody();
            if (body instanceof String) {
                str3 = (String) body;
            } else {
                str3 = body instanceof byte[] ? new String((byte[]) body, sg.a.f32172a) : null;
            }
            return new OnWebRequestComplete(th.F(str, httpResponse.getUrlString(), str3, new Integer(httpResponse.getStatusCode()), HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(httpResponse.getHeaders())));
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01151 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ SendAdViewerRequest $sendAdViewerRequest;

        public C01151(SendAdViewerRequest sendAdViewerRequest, AdObject adObject) {
            this.$sendAdViewerRequest = sendAdViewerRequest;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1 commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1;
            ByteString byteStringFromBase64$default;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1(this, cVar);
            }
            Object objInvoke = commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(objInvoke);
                if (objArr.length == 0) {
                    byteStringFromBase64$default = ByteString.EMPTY;
                } else {
                    Object obj = objArr[0];
                    m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    String strOptString = ((JSONObject) obj).optString(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
                    m.c(strOptString);
                    byteStringFromBase64$default = ProtobufExtensionsKt.fromBase64$default(strOptString, false, 1, null);
                }
                SendAdViewerRequest sendAdViewerRequest = this.$sendAdViewerRequest;
                ByteString opportunityId = this.$adObject.getOpportunityId();
                m.c(byteStringFromBase64$default);
                commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1.label = 1;
                objInvoke = sendAdViewerRequest.invoke(opportunityId, byteStringFromBase64$default, commonAdViewerExposedFunctionsKt$sendAdViewerRequest$1$invoke$1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objInvoke);
            }
            AdViewerResponseOuterClass.AdViewerResponse adViewerResponse = (AdViewerResponseOuterClass.AdViewerResponse) objInvoke;
            if (adViewerResponse.hasError()) {
                throw new IllegalArgumentException("Ad viewer request failed");
            }
            e eVar = new e();
            ByteString payload = adViewerResponse.getPayload();
            m.e(payload, "getPayload(...)");
            eVar.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, ProtobufExtensionsKt.toBase64$default(payload, false, 1, null));
            eVar.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD_VERSION, new Integer(adViewerResponse.getPayloadVersion()));
            return eVar.c();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01171 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ GetOperativeEventApi $getOperativeEventApi;

        public C01171(GetOperativeEventApi getOperativeEventApi, AdObject adObject) {
            this.$getOperativeEventApi = getOperativeEventApi;
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1 commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SPECIFIED_BY_AD_PLAYER;
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                byte[] bArrDecode = Base64.decode((String) obj2, 2);
                m.e(bArrDecode, "decode(...)");
                ByteString byteString = ByteStringsKt.toByteString(bArrDecode);
                GetOperativeEventApi getOperativeEventApi = this.$getOperativeEventApi;
                AdObject adObject = this.$adObject;
                commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1.label = 1;
                if (getOperativeEventApi.invoke(operativeEventType, adObject, byteString, commonAdViewerExposedFunctionsKt$sendOperativeEvent$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01181 implements ExposedFunction {
        final /* synthetic */ SendPrivacyUpdateRequest $sendPrivacyUpdateRequest;

        public C01181(SendPrivacyUpdateRequest sendPrivacyUpdateRequest) {
            this.$sendPrivacyUpdateRequest = sendPrivacyUpdateRequest;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1(this, cVar);
            }
            Object objInvoke = commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(objInvoke);
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
                int iOptInt = jSONObject.optInt("version");
                SendPrivacyUpdateRequest sendPrivacyUpdateRequest = this.$sendPrivacyUpdateRequest;
                m.c(strOptString);
                ByteString byteStringFromBase64$default = ProtobufExtensionsKt.fromBase64$default(strOptString, false, 1, null);
                commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1.label = 1;
                objInvoke = sendPrivacyUpdateRequest.invoke(iOptInt, byteStringFromBase64$default, commonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objInvoke);
            }
            PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse privacyUpdateResponse = (PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse) objInvoke;
            e eVar = new e();
            eVar.put("version", new Integer(privacyUpdateResponse.getVersion()));
            ByteString content = privacyUpdateResponse.getContent();
            m.e(content, "getContent(...)");
            eVar.put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, ProtobufExtensionsKt.toBase64$default(content, false, 1, null));
            return eVar.c();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setOrientation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01211 implements ExposedFunction {
        final /* synthetic */ AdObject $adObject;

        public C01211(AdObject adObject) {
            this.$adObject = adObject;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1 commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                String stringUtf8 = this.$adObject.getOpportunityId().toStringUtf8();
                m.e(stringUtf8, "toStringUtf8(...)");
                DisplayMessage.SetOrientation setOrientation = new DisplayMessage.SetOrientation(stringUtf8, iIntValue);
                commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1.label = 1;
                if (displayMessages.emit(setOrientation, commonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setPrivacy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01221 implements ExposedFunction {
        final /* synthetic */ SessionRepository $sessionRepository;

        public C01221(SessionRepository sessionRepository) {
            this.$sessionRepository = sessionRepository;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1 commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                SessionRepository sessionRepository = this.$sessionRepository;
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                byte[] bArrDecode = Base64.decode((String) obj2, 2);
                m.e(bArrDecode, "decode(...)");
                ByteString byteString = ByteStringsKt.toByteString(bArrDecode);
                commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1.label = 1;
                if (sessionRepository.setPrivacy(byteString, commonAdViewerExposedFunctionsKt$setPrivacy$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class C01231 implements ExposedFunction {
        final /* synthetic */ SessionRepository $sessionRepository;

        public C01231(SessionRepository sessionRepository) {
            this.$sessionRepository = sessionRepository;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
        public final Object invoke(Object[] objArr, c cVar) {
            CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1 commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1;
            if (cVar instanceof CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1) {
                commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1) cVar;
                int i4 = commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1(this, cVar);
                }
            } else {
                commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1(this, cVar);
            }
            Object obj = commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1.result;
            a aVar = a.f2840a;
            int i10 = commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1.label;
            if (i10 == 0) {
                n5.y(obj);
                SessionRepository sessionRepository = this.$sessionRepository;
                Object obj2 = objArr[0];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                byte[] bArrDecode = Base64.decode((String) obj2, 2);
                m.e(bArrDecode, "decode(...)");
                ByteString byteString = ByteStringsKt.toByteString(bArrDecode);
                commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1.label = 1;
                if (sessionRepository.setPrivacyFsm(byteString, commonAdViewerExposedFunctionsKt$setPrivacyFsm$1$invoke$1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    public static final ExposedFunction attributionRegisterClick(final AndroidAttribution androidAttribution, final AdObject adObject) {
        m.f(androidAttribution, "androidAttribution");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.attributionRegisterClick.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                AndroidAttribution androidAttribution2 = androidAttribution;
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                return androidAttribution2.registerClick((String) obj, adObject, cVar);
            }
        };
    }

    public static final ExposedFunction attributionRegisterView(final AndroidAttribution androidAttribution, final AdObject adObject) {
        m.f(androidAttribution, "androidAttribution");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.attributionRegisterView.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                AndroidAttribution androidAttribution2 = androidAttribution;
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                return androidAttribution2.registerView((String) obj, adObject, cVar);
            }
        };
    }

    public static final ExposedFunction captureScreenshot(final WebViewScreenCapture screenCapture, final AdObject adObject) {
        m.f(screenCapture, "screenCapture");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.captureScreenshot.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Integer numIntArg = CommonAdViewerExposedFunctionsKt.intArg(objArr, 0, "quality");
                int iIntValue = numIntArg != null ? numIntArg.intValue() : 50;
                Number numberNumberArg = CommonAdViewerExposedFunctionsKt.numberArg(objArr, 1, "samplingRate");
                double dDoubleValue = numberNumberArg != null ? numberNumberArg.doubleValue() : 1.0d;
                if (iIntValue < 0 || iIntValue >= 101) {
                    throw new IllegalArgumentException(l.c.e(iIntValue, "quality must be in 0..100, was ").toString());
                }
                if (dDoubleValue > 0.0d && dDoubleValue <= 1.0d) {
                    return screenCapture.captureScreenshot(adObject, iIntValue, dDoubleValue, cVar);
                }
                throw new IllegalArgumentException(("samplingRate must be in (0, 1], was " + dDoubleValue).toString());
            }
        };
    }

    public static final ExposedFunction clearStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.clearStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.clear((String) obj, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction deleteStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.deleteStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.delete((String) obj, (String) obj2, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction download(CacheFile cacheFile, AdObject adObject, SessionRepository sessionRepository) {
        m.f(cacheFile, "cacheFile");
        m.f(adObject, "adObject");
        m.f(sessionRepository, "sessionRepository");
        return new C00831(sessionRepository, cacheFile, adObject);
    }

    public static final ExposedFunction downloadWithProgress(final CacheFile cacheFile, final AdObject adObject) {
        m.f(cacheFile, "cacheFile");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.downloadWithProgress.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws JSONException {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("url");
                JSONArray jSONArray = (JSONArray) l.L(objArr, 2);
                int iOptInt = jSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
                Object objL = l.L(objArr, 1);
                Number number = objL instanceof Number ? (Number) objL : null;
                if (number == null) {
                    throw new IllegalStateException("intervalMs is required");
                }
                int iIntValue = number.intValue();
                String string2 = UUID.randomUUID().toString();
                m.e(string2, "toString(...)");
                return new g(z.p0(new g("url", string), new g("downloadId", string2)), k.j(new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1(cacheFile, string, adObject, jSONArray, iOptInt, iIntValue, string2, null)));
            }
        };
    }

    /* JADX INFO: renamed from: getAdContext-yLuu4LI, reason: not valid java name */
    public static final ExposedFunction m158getAdContextyLuu4LI(final AndroidGetAdPlayerContext getAndroidAdPlayerContext, final String adData, final String impressionConfig, final String adDataRefreshToken, final IsOMActivated isOMActivated, final AdObject adObject) {
        m.f(getAndroidAdPlayerContext, "getAndroidAdPlayerContext");
        m.f(adData, "adData");
        m.f(impressionConfig, "impressionConfig");
        m.f(adDataRefreshToken, "adDataRefreshToken");
        m.f(isOMActivated, "isOMActivated");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getAdContext$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws JSONException {
                AdRefreshState adRefreshState;
                String str = adData;
                String str2 = impressionConfig;
                String str3 = adDataRefreshToken;
                AndroidGetAdPlayerContext androidGetAdPlayerContext = getAndroidAdPlayerContext;
                AdObject adObject2 = adObject;
                IsOMActivated isOMActivated2 = isOMActivated;
                e eVar = new e();
                eVar.put(HandleInvocationsFromAdViewer.KEY_AD_DATA, str);
                eVar.put(HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, str2);
                eVar.put(HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, str3);
                eVar.put(HandleInvocationsFromAdViewer.KEY_NATIVE_CONTEXT, androidGetAdPlayerContext.invoke());
                eVar.put(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject2.getTrackingToken(), false, 1, null));
                JSONObject data = adObject2.getLoadOptions().getData();
                if (data != null && data.length() != 0) {
                    Iterator<String> itKeys = data.keys();
                    m.e(itKeys, "keys(...)");
                    rg.j jVarB = rg.l.B(itKeys);
                    JSONObject jSONObject = new JSONObject();
                    for (String str4 : (rg.a) jVarB) {
                        if (!m.a(str4, LegacyLoadUseCase.KEY_AD_MARKUP) && !m.a(str4, "objectId")) {
                            jSONObject = jSONObject.put(str4, data.get(str4));
                            m.e(jSONObject, "put(...)");
                        }
                    }
                    eVar.put(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, jSONObject);
                }
                if (isOMActivated2.invoke()) {
                    eVar.put(HandleInvocationsFromAdViewer.KEY_OMID, z.p0(new g(HandleInvocationsFromAdViewer.KEY_OMJS_SESSION, UnityAdsConstants.OpenMeasurement.OM_JS_URL_SESSION), new g(HandleInvocationsFromAdViewer.KEY_OMJS_SERVICE, UnityAdsConstants.OpenMeasurement.OM_JS_URL_SERVICE)));
                }
                eVar.put(HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, Boolean.valueOf(adObject2.isHeaderBidding()));
                String string = ProtobufExtensionsKt.toUUID(adObject2.getOpportunityId()).toString();
                m.e(string, "toString(...)");
                eVar.put("impressionOpportunityId", string);
                AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData = adObject2.getWebViewLessLoadingRequiredData();
                if (webViewLessLoadingRequiredData != null && (adRefreshState = webViewLessLoadingRequiredData.getAdRefreshState()) != null) {
                    eVar.put(HandleInvocationsFromAdViewer.KEY_AD_REFRESH_INVALIDATION_REASON, AdRefreshStateKt.getInvalidationReason(adRefreshState));
                }
                return eVar.c();
            }
        };
    }

    public static final ExposedFunction getAllowedPii(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getAllowedPii.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return Base64.encodeToString(((AllowedPiiOuterClass.AllowedPii) ((h1) deviceInfoRepository.getAllowedPii()).getValue()).toByteArray(), 2);
            }
        };
    }

    public static final ExposedFunction getBlackPixelPercentage(final WebViewScreenCapture screenCapture, final AdObject adObject) {
        m.f(screenCapture, "screenCapture");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getBlackPixelPercentage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Integer numIntArg = CommonAdViewerExposedFunctionsKt.intArg(objArr, 0, "threshold");
                int iIntValue = numIntArg != null ? numIntArg.intValue() : 10;
                if (iIntValue < 0 || iIntValue >= 256) {
                    throw new IllegalArgumentException(l.c.e(iIntValue, "threshold must be in 0..255, was ").toString());
                }
                return screenCapture.getBlackPixelPercentage(adObject, iIntValue, cVar);
            }
        };
    }

    public static final ExposedFunction getConnectionType(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getConnectionType.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return deviceInfoRepository.getConnectionType();
            }
        };
    }

    public static final ExposedFunction getDeviceMaxVolume(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return new Double(deviceInfoRepository.getMaxVolume());
            }
        };
    }

    public static final ExposedFunction getDeviceVolume(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getDeviceVolume.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return new Double(deviceInfoRepository.getVolume());
            }
        };
    }

    public static final ExposedFunction getExtra(final SessionRepository sessionRepository, final AdObject adObject) {
        m.f(sessionRepository, "sessionRepository");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getExtra.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                InitializationConfigurationInternal initializationConfiguration;
                Map<String, String> extras;
                LoadConfiguration loadConfiguration;
                Map<String, String> extras2;
                ShowConfiguration showConfiguration;
                Map<String, String> extras3;
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                int iHashCode = str.hashCode();
                if (iHashCode == 3237136) {
                    if (!str.equals("init") || (initializationConfiguration = sessionRepository.getInitializationConfiguration()) == null || (extras = initializationConfiguration.getExtras()) == null) {
                        return null;
                    }
                    return extras.get(str2);
                }
                if (iHashCode == 3327206) {
                    if (!str.equals("load") || (loadConfiguration = adObject.getLoadConfiguration()) == null || (extras2 = loadConfiguration.getExtras()) == null) {
                        return null;
                    }
                    return extras2.get(str2);
                }
                if (iHashCode == 3529469 && str.equals("show") && (showConfiguration = adObject.getShowConfiguration()) != null && (extras3 = showConfiguration.getExtras()) != null) {
                    return extras3.get(str2);
                }
                return null;
                return null;
            }
        };
    }

    public static final ExposedFunction getKeysStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getKeysStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = objArr[2];
                m.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                Storage.getKeys((String) obj, (String) obj2, (Boolean) obj3, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction getPrivacy(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new C00921(sessionRepository);
    }

    public static final ExposedFunction getPrivacyFsm(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new C00931(sessionRepository);
    }

    public static final ExposedFunction getScreenHeight(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getScreenHeight.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return new Integer(deviceInfoRepository.getScreenHeight());
            }
        };
    }

    public static final ExposedFunction getScreenWidth(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getScreenWidth.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return new Integer(deviceInfoRepository.getScreenWidth());
            }
        };
    }

    public static final ExposedFunction getSessionToken(final SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getSessionToken.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return ProtobufExtensionsKt.toBase64$default(sessionRepository.getSessionToken(), false, 1, null);
            }
        };
    }

    public static final ExposedFunction getStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.getStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.get((String) obj, (String) obj2, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction hbTokenIncrementStarts(final SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                sessionRepository.incrementTokenStartsCount();
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction hbTokenIncrementWins(final SessionRepository sessionRepository, final AdObject adObject) {
        m.f(sessionRepository, "sessionRepository");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                if (adObject.getWebViewLessLoadingRequiredData() == null) {
                    sessionRepository.incrementTokenWinsCount();
                }
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction hbTokenReset(final SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.hbTokenReset.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                sessionRepository.resetTokenCounters();
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction incrementBannerImpressionCount(final SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                sessionRepository.incrementBannerImpressionCount();
                return r.f34459a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer intArg(Object[] objArr, int i4, String str) {
        Number numberNumberArg = numberArg(objArr, i4, str);
        if (numberNumberArg == null) {
            return null;
        }
        double dDoubleValue = numberNumberArg.doubleValue();
        if (dDoubleValue % 1.0d == 0.0d && -2.147483648E9d <= dDoubleValue && dDoubleValue <= 2.147483647E9d) {
            return Integer.valueOf((int) dDoubleValue);
        }
        throw new IllegalArgumentException((str + " must be an integer, was " + numberNumberArg).toString());
    }

    public static final ExposedFunction isAttributionAvailable(final AndroidAttribution androidAttribution) {
        m.f(androidAttribution, "androidAttribution");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.isAttributionAvailable.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return androidAttribution.isAvailable(cVar);
            }
        };
    }

    public static final ExposedFunction isFileCached(final GetIsFileCache getIfFileCache) {
        m.f(getIfFileCache, "getIfFileCache");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.isFileCached.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                return getIfFileCache.invoke((String) obj, cVar);
            }
        };
    }

    public static final ExposedFunction isOfferwallAdReady(final GetIsOfferwallAdReady getIsOfferwallAdReady) {
        m.f(getIsOfferwallAdReady, "getIsOfferwallAdReady");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.isOfferwallAdReady.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                String strOptString = ((JSONObject) obj).optString(HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME);
                GetIsOfferwallAdReady getIsOfferwallAdReady2 = getIsOfferwallAdReady;
                m.c(strOptString);
                return getIsOfferwallAdReady2.invoke(strOptString, cVar);
            }
        };
    }

    public static final ExposedFunction loadOfferwallAd(LoadOfferwallAd loadOfferwallAd, AdObject adObject) {
        m.f(loadOfferwallAd, "loadOfferwallAd");
        m.f(adObject, "adObject");
        return new C01051(adObject, loadOfferwallAd);
    }

    public static final ExposedFunction markCampaignStateShown(final CampaignRepository campaignRepository, final AdObject adObject) {
        m.f(campaignRepository, "campaignRepository");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.markCampaignStateShown.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                campaignRepository.setShowTimestamp(adObject.getOpportunityId());
                return r.f34459a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number numberArg(Object[] objArr, int i4, String str) {
        Object objL = l.L(objArr, i4);
        if (objL == null) {
            return null;
        }
        Number number = objL instanceof Number ? (Number) objL : null;
        if (number != null) {
            return number;
        }
        throw new IllegalArgumentException(str + " must be a number, was " + objL);
    }

    public static final ExposedFunction omFinishSession(OmFinishSession omFinishSession, AdObject adObject) {
        m.f(omFinishSession, "omFinishSession");
        m.f(adObject, "adObject");
        return new C01071(omFinishSession, adObject);
    }

    public static final ExposedFunction omGetData(GetOmData getOmData) {
        m.f(getOmData, "getOmData");
        return new C01081(getOmData);
    }

    public static final ExposedFunction omImpression(OmImpressionOccurred omImpressionOccurred, AdObject adObject) {
        m.f(omImpressionOccurred, "omImpressionOccurred");
        m.f(adObject, "adObject");
        return new C01091(omImpressionOccurred, adObject);
    }

    public static final ExposedFunction omStartSession(AndroidOmInteraction omStartSession, AdObject adObject) {
        m.f(omStartSession, "omStartSession");
        m.f(adObject, "adObject");
        return new C01101(omStartSession, adObject);
    }

    public static final ExposedFunction openUrl(final AdObject adObject, final HandleOpenUrl handleOpenUrl) {
        m.f(adObject, "adObject");
        m.f(handleOpenUrl, "handleOpenUrl");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.openUrl.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object objL = l.L(objArr, 1);
                JSONObject jSONObject = objL instanceof JSONObject ? (JSONObject) objL : null;
                String strOptString = jSONObject != null ? jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME) : null;
                String strOptString2 = jSONObject != null ? jSONObject.optString(HandleInvocationsFromAdViewer.KEY_ACTION, "android.intent.action.VIEW") : null;
                JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS) : null;
                return handleOpenUrl.invoke(adObject, str, strOptString, strOptString2, jSONObjectOptJSONObject != null ? JSONObjectExtensionsKt.toBuiltInMap(jSONObjectOptJSONObject) : null, jSONObject != null ? jSONObject.optBoolean(HandleInvocationsFromAdViewer.KEY_USE_ACTIVITY_FOR_RESULT) : false, cVar);
            }
        };
    }

    public static final ExposedFunction readStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.readStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.read((String) obj, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction refreshAdData(Refresh refresh, AdObject adObject) {
        m.f(refresh, "refresh");
        m.f(adObject, "adObject");
        return new C01131(refresh, adObject);
    }

    public static final ExposedFunction request(RequestType type, ExecuteAdViewerRequest executeAdViewerRequest) {
        m.f(type, "type");
        m.f(executeAdViewerRequest, "executeAdViewerRequest");
        return new C01141(executeAdViewerRequest, type);
    }

    public static final ExposedFunction sendAdViewerRequest(SendAdViewerRequest sendAdViewerRequest, AdObject adObject) {
        m.f(sendAdViewerRequest, "sendAdViewerRequest");
        m.f(adObject, "adObject");
        return new C01151(sendAdViewerRequest, adObject);
    }

    public static final ExposedFunction sendDiagnosticEvent(final SendDiagnosticEvent sendDiagnosticEvent, final AdObject adObject) {
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                String string;
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj2;
                e eVar = new e();
                Iterator<String> itKeys = jSONObject.keys();
                m.e(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eVar.put(next, jSONObject.getString(next));
                }
                e eVarC = eVar.c();
                Object objL = l.L(objArr, 2);
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, (objL == null || (string = objL.toString()) == null) ? null : new Double(Double.parseDouble(string)), eVarC, (Map) null, adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction sendOperativeEvent(GetOperativeEventApi getOperativeEventApi, AdObject adObject) {
        m.f(getOperativeEventApi, "getOperativeEventApi");
        m.f(adObject, "adObject");
        return new C01171(getOperativeEventApi, adObject);
    }

    public static final ExposedFunction sendPrivacyUpdateRequest(SendPrivacyUpdateRequest sendPrivacyUpdateRequest) {
        m.f(sendPrivacyUpdateRequest, "sendPrivacyUpdateRequest");
        return new C01181(sendPrivacyUpdateRequest);
    }

    public static final ExposedFunction setAllowedPii(final DeviceInfoRepository deviceInfoRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.setAllowedPii.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                h1 h1Var;
                Object value;
                final AllowedPiiKt.Dsl dsl_create;
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                q0 allowedPii = deviceInfoRepository.getAllowedPii();
                do {
                    h1Var = (h1) allowedPii;
                    value = h1Var.getValue();
                    AllowedPiiKt.Dsl.Companion companion = AllowedPiiKt.Dsl.Companion;
                    AllowedPiiOuterClass.AllowedPii.Builder builder = ((AllowedPiiOuterClass.AllowedPii) value).toBuilder();
                    m.e(builder, "toBuilder(...)");
                    dsl_create = companion._create(builder);
                    Object objOpt = jSONObject.opt("idfa");
                    Boolean bool = objOpt instanceof Boolean ? (Boolean) objOpt : null;
                    if (bool != null) {
                        new p(dsl_create) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$2
                            @Override // qg.l
                            public Object get() {
                                return Boolean.valueOf(((AllowedPiiKt.Dsl) this.receiver).getIdfa());
                            }

                            @Override // qg.h
                            public void set(Object obj2) {
                                ((AllowedPiiKt.Dsl) this.receiver).setIdfa(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool);
                    }
                    Object objOpt2 = jSONObject.opt("idfv");
                    Boolean bool2 = objOpt2 instanceof Boolean ? (Boolean) objOpt2 : null;
                    if (bool2 != null) {
                        new p(dsl_create) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$4
                            @Override // qg.l
                            public Object get() {
                                return Boolean.valueOf(((AllowedPiiKt.Dsl) this.receiver).getIdfv());
                            }

                            @Override // qg.h
                            public void set(Object obj2) {
                                ((AllowedPiiKt.Dsl) this.receiver).setIdfv(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool2);
                    }
                    Object objOpt3 = jSONObject.opt("appset_id");
                    Boolean bool3 = objOpt3 instanceof Boolean ? (Boolean) objOpt3 : null;
                    if (bool3 != null) {
                        new p(dsl_create) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$6
                            @Override // qg.l
                            public Object get() {
                                return Boolean.valueOf(((AllowedPiiKt.Dsl) this.receiver).getAppsetId());
                            }

                            @Override // qg.h
                            public void set(Object obj2) {
                                ((AllowedPiiKt.Dsl) this.receiver).setAppsetId(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool3);
                    }
                } while (!h1Var.i(value, dsl_create._build()));
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction setOpportunityTTL(final AdObject adObject) {
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.setOpportunityTTL.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                q0 ttl = adObject.getTtl();
                tg.g gVar = tg.a.f33001b;
                tg.a aVar = new tg.a(th.O(iIntValue, tg.c.SECONDS));
                h1 h1Var = (h1) ttl;
                h1Var.getClass();
                h1Var.k(null, aVar);
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction setOrientation(AdObject adObject) {
        m.f(adObject, "adObject");
        return new C01211(adObject);
    }

    public static final ExposedFunction setPrivacy(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new C01221(sessionRepository);
    }

    public static final ExposedFunction setPrivacyFsm(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        return new C01231(sessionRepository);
    }

    public static final ExposedFunction setStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.setStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.set((String) obj, (String) obj2, objArr[2], new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }

    public static final ExposedFunction showOfferwallAd() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.showOfferwallAd.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction updateCampaignState(final CampaignRepository campaignRepository, final AdObject adObject) {
        m.f(campaignRepository, "campaignRepository");
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.updateCampaignState.1
            /* JADX WARN: Code duplicated, block: B:24:0x0069  */
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                CampaignStateOuterClass.Campaign campaign_build;
                Object objJ = l.J(objArr);
                JSONObject jSONObject = objJ instanceof JSONObject ? (JSONObject) objJ : null;
                if (jSONObject == null) {
                    throw new IllegalArgumentException("Update campaign state requires a JSONObject");
                }
                String strOptString = jSONObject.optString("data");
                if (strOptString == null || sg.k.s0(strOptString)) {
                    throw new IllegalArgumentException("Update campaign state requires a data string");
                }
                int iOptInt = jSONObject.optInt("dataVersion");
                if (iOptInt == 0) {
                    throw new IllegalArgumentException("Update campaign state requires a dataVersion integer");
                }
                ByteString opportunityId = adObject.getOpportunityId();
                String placementId = adObject.getPlacementId();
                ByteString byteStringFromBase64$default = ProtobufExtensionsKt.fromBase64$default(strOptString, false, 1, null);
                if (byteStringFromBase64$default.isEmpty()) {
                    throw new IllegalArgumentException("Update campaign state requires a non-empty data byte string");
                }
                CampaignStateOuterClass.Campaign campaign = campaignRepository.getCampaign(opportunityId);
                if (campaign != null) {
                    CampaignKt.Dsl.Companion companion = CampaignKt.Dsl.Companion;
                    CampaignStateOuterClass.Campaign.Builder builder = campaign.toBuilder();
                    m.e(builder, "toBuilder(...)");
                    CampaignKt.Dsl dsl_create = companion._create(builder);
                    dsl_create.setData(byteStringFromBase64$default);
                    dsl_create.setDataVersion(iOptInt);
                    campaign_build = dsl_create._build();
                    if (campaign_build == null) {
                        CampaignKt.Dsl.Companion companion2 = CampaignKt.Dsl.Companion;
                        CampaignStateOuterClass.Campaign.Builder builderNewBuilder = CampaignStateOuterClass.Campaign.newBuilder();
                        m.e(builderNewBuilder, "newBuilder(...)");
                        CampaignKt.Dsl dsl_create2 = companion2._create(builderNewBuilder);
                        dsl_create2.setData(byteStringFromBase64$default);
                        dsl_create2.setDataVersion(iOptInt);
                        dsl_create2.setPlacementId(placementId);
                        dsl_create2.setImpressionOpportunityId(opportunityId);
                        campaign_build = dsl_create2._build();
                    }
                } else {
                    CampaignKt.Dsl.Companion companion3 = CampaignKt.Dsl.Companion;
                    CampaignStateOuterClass.Campaign.Builder builderNewBuilder2 = CampaignStateOuterClass.Campaign.newBuilder();
                    m.e(builderNewBuilder2, "newBuilder(...)");
                    CampaignKt.Dsl dsl_create3 = companion3._create(builderNewBuilder2);
                    dsl_create3.setData(byteStringFromBase64$default);
                    dsl_create3.setDataVersion(iOptInt);
                    dsl_create3.setPlacementId(placementId);
                    dsl_create3.setImpressionOpportunityId(opportunityId);
                    campaign_build = dsl_create3._build();
                }
                campaignRepository.setCampaign(opportunityId, campaign_build);
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction updateTrackingToken(final AdObject adObject) {
        m.f(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.updateTrackingToken.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) {
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                String strOptString = ((JSONObject) obj).optString(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
                if (strOptString != null && strOptString.length() != 0) {
                    adObject.setTrackingToken(ProtobufExtensionsKt.fromBase64$default(strOptString, false, 1, null));
                }
                return r.f34459a;
            }
        };
    }

    public static final ExposedFunction writeStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt.writeStorage.1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kg.e
            public final Object invoke(Object[] objArr, c cVar) throws Throwable {
                j jVar = new j(hj.l(cVar));
                Object obj = objArr[0];
                m.d(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.write((String) obj, new ContinuationFromCallback(jVar));
                Object objA = jVar.a();
                a aVar = a.f2840a;
                return objA;
            }
        };
    }
}
