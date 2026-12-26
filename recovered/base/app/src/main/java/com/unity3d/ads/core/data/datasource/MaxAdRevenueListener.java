package com.unity3d.ads.core.data.datasource;

import ag.c;
import android.os.Bundle;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.model.AdRevenueData;
import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.ClientInfoOuterClass;
import java.util.Set;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import sg.k;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MaxAdRevenueListener {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_AD_FORMAT = "ad_format";
    private static final String KEY_COUNTRY_CODE = "country_code";
    private static final String KEY_MAX_AD_UNIT_ID = "max_ad_unit_id";
    private static final String KEY_NETWORK_NAME = "network_name";
    private static final String KEY_REVENUE = "revenue";
    private static final String KEY_THIRD_PARTY_AD_PLACEMENT_ID = "third_party_ad_placement_id";
    private static final int MAX_STRING_LENGTH = 500;
    private final HandleAdRevenueEvent handleAdRevenueEvent;
    private final Logger logger;
    private final c0 scope;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2", f = "MaxAdRevenueListener.kt", l = {45}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ Bundle $messageData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Bundle bundle, c cVar) {
            super(2, cVar);
            this.$messageData = bundle;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return MaxAdRevenueListener.this.new AnonymousClass2(this.$messageData, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            AdRevenueData adRevenueData;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    AdRevenueData revenueBundle = MaxAdRevenueListener.this.parseRevenueBundle(this.$messageData);
                    if (revenueBundle != null) {
                        HandleAdRevenueEvent handleAdRevenueEvent = MaxAdRevenueListener.this.handleAdRevenueEvent;
                        ClientInfoOuterClass.MediationProvider mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_MAX;
                        AdRevenueOrigin adRevenueOrigin = AdRevenueOrigin.AUTOMATIC_COLLECTION;
                        this.L$0 = revenueBundle;
                        this.label = 1;
                        if (handleAdRevenueEvent.invoke(revenueBundle, mediationProvider, adRevenueOrigin, this) == aVar) {
                            return aVar;
                        }
                        adRevenueData = revenueBundle;
                    } else {
                        Logger.DefaultImpls.trace$default(MaxAdRevenueListener.this.logger, "Failed to parse revenue event", null, 2, null);
                    }
                    return r.f34459a;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adRevenueData = (AdRevenueData) this.L$0;
                n5.y(obj);
                Logger.DefaultImpls.trace$default(MaxAdRevenueListener.this.logger, "Ad revenue event sent: revenue=" + adRevenueData.getRevenue() + ", network=" + adRevenueData.getNetworkName(), null, 2, null);
            } catch (Exception e10) {
                MaxAdRevenueListener.this.logger.trace("Failed to process ad revenue event", e10);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public MaxAdRevenueListener(HandleAdRevenueEvent handleAdRevenueEvent, c0 scope, Logger logger) {
        m.f(handleAdRevenueEvent, "handleAdRevenueEvent");
        m.f(scope, "scope");
        m.f(logger, "logger");
        this.handleAdRevenueEvent = handleAdRevenueEvent;
        this.scope = scope;
        this.logger = logger;
    }

    private final String bundleToTraceString(Bundle bundle) {
        try {
            if (bundle.isEmpty()) {
                return "{}";
            }
            Set<String> setKeySet = bundle.keySet();
            m.e(setKeySet, "keySet(...)");
            return wf.m.s0(setKeySet, null, "{", "}", new af.i(bundle, 14), 25);
        } catch (Throwable unused) {
            return "<error serializing bundle>";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence bundleToTraceString$lambda$1(Bundle bundle, String str) {
        String string;
        StringBuilder sb2;
        try {
            Object obj = bundle.get(str);
            if (obj == null) {
                string = "null";
            } else if (obj instanceof String) {
                if (((String) obj).length() <= 500) {
                    sb2 = new StringBuilder("\"");
                    sb2.append((String) obj);
                    sb2.append('\"');
                } else {
                    sb2 = new StringBuilder("\"");
                    sb2.append(k.T0(500, (String) obj));
                    sb2.append("...\"");
                }
                string = sb2.toString();
            } else {
                string = obj.toString();
            }
            return str + '=' + string;
        } catch (Throwable unused) {
            return l.c.y(str, "=<error>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMessageReceived$lambda$0(MaxAdRevenueListener maxAdRevenueListener, Bundle bundle) {
        return "Ad revenue subscribed event (raw): " + maxAdRevenueListener.bundleToTraceString(bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r0.equals("REWARDED_INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r0.equals("REWARDED_INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r0.equals("REWARDED") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        if (r0.equals("INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        if (r0.equals("INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.unity3d.ads.core.data.model.AdRevenueAdFormat parseMaxAdFormatString(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L7a
            boolean r0 = sg.k.s0(r3)
            if (r0 == 0) goto La
            goto L7a
        La:
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r3.toUpperCase(r0)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.m.e(r0, r1)
            int r1 = r0.hashCode()
            switch(r1) {
                case -1999289321: goto L68;
                case -1372958932: goto L5c;
                case 2374915: goto L50;
                case 69823676: goto L47;
                case 543046670: goto L3b;
                case 1654540619: goto L32;
                case 1854800829: goto L29;
                case 1951953708: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L70
        L1d:
            java.lang.String r1 = "BANNER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L26
            goto L70
        L26:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.BANNER
            return r3
        L29:
            java.lang.String r1 = "REWARDED_INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L32:
            java.lang.String r1 = "REWARDED_INTER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L3b:
            java.lang.String r1 = "REWARDED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L44:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED
            return r3
        L47:
            java.lang.String r1 = "INTER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L70
        L50:
            java.lang.String r1 = "MREC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L70
        L59:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.MREC
            return r3
        L5c:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L70
        L65:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL
            return r3
        L68:
            java.lang.String r1 = "NATIVE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L77
        L70:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat$Companion r0 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.Companion
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = r0.fromString(r3)
            return r3
        L77:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.NATIVE
            return r3
        L7a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener.parseMaxAdFormatString(java.lang.String):com.unity3d.ads.core.data.model.AdRevenueAdFormat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    public final AdRevenueData parseRevenueBundle(Bundle bundle) {
        Double dValueOf;
        String string;
        String strValidateString;
        String string2;
        String strValidateString2;
        String string3;
        String strValidateString3;
        String string4;
        String strValidateString4;
        try {
            if (bundle.containsKey(KEY_REVENUE)) {
                double d10 = bundle.getDouble(KEY_REVENUE);
                if (d10 < 0.0d || Math.abs(d10) > Double.MAX_VALUE) {
                    Logger.DefaultImpls.trace$default(this.logger, "Invalid or missing revenue in revenue event: " + d10, null, 2, null);
                } else {
                    dValueOf = Double.valueOf(d10);
                }
                string = bundle.getString(KEY_COUNTRY_CODE);
                if (string != null) {
                    strValidateString = validateString(string);
                } else {
                    strValidateString = null;
                }
                string2 = bundle.getString(KEY_NETWORK_NAME);
                if (string2 != null) {
                    strValidateString2 = validateString(string2);
                } else {
                    strValidateString2 = null;
                }
                string3 = bundle.getString(KEY_MAX_AD_UNIT_ID);
                if (string3 != null) {
                    strValidateString3 = validateString(string3);
                } else {
                    strValidateString3 = null;
                }
                string4 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
                if (string4 != null) {
                    strValidateString4 = validateString(string4);
                } else {
                    strValidateString4 = null;
                }
                return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, strValidateString4, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
            }
            Logger.DefaultImpls.trace$default(this.logger, "Missing revenue key in revenue event", null, 2, null);
            dValueOf = null;
            string = bundle.getString(KEY_COUNTRY_CODE);
            if (string != null) {
                strValidateString = validateString(string);
            } else {
                strValidateString = null;
            }
            string2 = bundle.getString(KEY_NETWORK_NAME);
            if (string2 != null) {
                strValidateString2 = validateString(string2);
            } else {
                strValidateString2 = null;
            }
            string3 = bundle.getString(KEY_MAX_AD_UNIT_ID);
            if (string3 != null) {
                strValidateString3 = validateString(string3);
            } else {
                strValidateString3 = null;
            }
            string4 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
            if (string4 != null) {
                strValidateString4 = validateString(string4);
            } else {
                strValidateString4 = null;
            }
            return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, strValidateString4, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
        } catch (Exception e10) {
            this.logger.trace("Failed to parse revenue Bundle", e10);
            return null;
        }
    }

    private final String validateString(String str) {
        if (k.s0(str) || str.length() > 500) {
            return null;
        }
        return str;
    }

    public final void onMessageReceived(Bundle messageData) {
        m.f(messageData, "messageData");
        this.logger.trace(new a(1, this, messageData));
        e0.D(this.scope, null, null, new AnonymousClass2(messageData, null), 3);
    }
}
