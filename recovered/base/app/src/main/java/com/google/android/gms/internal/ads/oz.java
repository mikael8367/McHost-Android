package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oz implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11444a;

    public static int a(Context context, Map map, String str, int i4) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                a8.f fVar = v7.p.f34156g.f34157a;
                i4 = a8.f.b(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                String strQ = s.f0.q(new StringBuilder(str.length() + 34 + str2.length()), "Could not parse ", str, " in a video GMSG: ", str2);
                int i10 = z7.z.f37050b;
                a8.m.f(strQ);
            }
        }
        if (z7.z.m()) {
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + length + 30 + String.valueOf(str2).length() + 6 + 1);
            a4.a.u(sb2, "Parse pixels for ", str, ", got string ", str2);
            sb2.append(", int ");
            sb2.append(i4);
            sb2.append(".");
            z7.z.k(sb2.toString());
        }
        return i4;
    }

    public static void b(yy yyVar, Map map) {
        vy vyVar = yyVar.C;
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                int i4 = Integer.parseInt(str);
                if (vyVar != null) {
                    vyVar.B(i4);
                }
            } catch (NumberFormatException unused) {
                String strJ = l.c.j("Could not parse buffer parameters in loadControl video GMSG: (", str, ", ", str2, ")");
                int i10 = z7.z.f37050b;
                a8.m.f(strJ);
                return;
            }
        }
        if (str2 != null) {
            int i11 = Integer.parseInt(str2);
            if (vyVar != null) {
                vyVar.C(i11);
            }
        }
        if (str3 != null) {
            int i12 = Integer.parseInt(str3);
            if (vyVar != null) {
                vyVar.f(i12);
            }
        }
        if (str4 != null) {
            int i13 = Integer.parseInt(str4);
            if (vyVar != null) {
                vyVar.g(i13);
            }
        }
        if (str5 != null) {
            int i14 = Integer.parseInt(str5);
            if (vyVar == null) {
                return;
            }
            vyVar.h(i14);
        }
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        int iMin;
        int iMin2;
        int i4;
        Integer numValueOf;
        boolean z2;
        int i10;
        yy yyVar;
        vy vyVar;
        u00 u00Var = (u00) obj;
        String str = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
        if (str == null) {
            int i11 = z7.z.f37050b;
            a8.m.f("Action missing from video GMSG.");
            return;
        }
        Integer numValueOf2 = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer numZ = (u00Var.I0() == null || (yyVar = (yy) u00Var.I0().f10805f) == null || (vyVar = yyVar.C) == null) ? null : vyVar.z();
        if (numValueOf2 != null && numZ != null && !numValueOf2.equals(numZ) && !str.equals("load")) {
            Locale locale = Locale.US;
            int i12 = z7.z.f37050b;
            a8.m.e("Event intended for player " + numValueOf2 + ", but sent to player " + numZ + " - event ignored");
            return;
        }
        if (a8.m.j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb2 = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb2.append("Video GMSG: ");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(string);
            a8.m.a(sb2.toString());
        }
        if (str.equals("background")) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                a8.m.f("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                u00Var.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                a8.m.f("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                a8.m.f("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                u00Var.v(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                a8.m.f("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if (str.equals("decoderProps")) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                a8.m.f("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                u00Var.c("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            for (String str5 : str4.split(",")) {
                map3.put(str5, z7.x.a(str5.trim()));
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            u00Var.c("onVideoEvent", map4);
            return;
        }
        n8 n8VarI0 = u00Var.I0();
        if (n8VarI0 == null) {
            a8.m.f("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = str.equals("new");
        boolean zEquals2 = str.equals("position");
        if (zEquals || zEquals2) {
            Context context = u00Var.getContext();
            int iA = a(context, map, "x", 0);
            int iA2 = a(context, map, "y", 0);
            int iA3 = a(context, map, "w", -1);
            ul ulVar = yl.Z4;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                iMin = iA3 == -1 ? u00Var.b0() : Math.min(iA3, u00Var.b0());
            } else {
                if (z7.z.m()) {
                    int iB0 = u00Var.b0();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iA).length() + a4.a.c(String.valueOf(iA3).length() + 72, 4, String.valueOf(iB0)) + 1);
                    sb3.append("Calculate width with original width ");
                    sb3.append(iA3);
                    sb3.append(", videoHost.getVideoBoundingWidth() ");
                    sb3.append(iB0);
                    sb3.append(", x ");
                    sb3.append(iA);
                    sb3.append(".");
                    z7.z.k(sb3.toString());
                }
                iMin = Math.min(iA3, u00Var.b0() - iA);
            }
            int iA4 = a(context, map, "h", -1);
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                iMin2 = iA4 == -1 ? u00Var.o() : Math.min(iA4, u00Var.o());
            } else {
                if (z7.z.m()) {
                    int iO = u00Var.o();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(iA2).length() + a4.a.c(String.valueOf(iA4).length() + 75, 4, String.valueOf(iO)) + 1);
                    sb4.append("Calculate height with original height ");
                    sb4.append(iA4);
                    sb4.append(", videoHost.getVideoBoundingHeight() ");
                    sb4.append(iO);
                    sb4.append(", y ");
                    sb4.append(iA2);
                    sb4.append(".");
                    z7.z.k(sb4.toString());
                }
                iMin2 = Math.min(iA4, u00Var.o() - iA2);
            }
            try {
                i4 = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i4 = 0;
            }
            boolean z8 = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || ((yy) n8VarI0.f10805f) != null) {
                w8.z.d("The underlay may only be modified from the UI thread.");
                yy yyVar2 = (yy) n8VarI0.f10805f;
                if (yyVar2 != null) {
                    yyVar2.l(iA, iA2, iMin, iMin2);
                    return;
                }
                return;
            }
            dz dzVar = new dz((String) map.get("flags"));
            if (((yy) n8VarI0.f10805f) == null) {
                f10 f10Var = (f10) n8VarI0.f10802c;
                k10 k10Var = f10Var.f7826a;
                r41.l((dm) k10Var.f9625k0.f11259c, k10Var.f9623i0, "vpr2");
                yy yyVar3 = new yy((Context) n8VarI0.f10801b, f10Var, i4, z8, (dm) f10Var.f7826a.f9625k0.f11259c, dzVar, (se0) n8VarI0.f10804e);
                n8VarI0.f10805f = yyVar3;
                ((f10) n8VarI0.f10803d).addView(yyVar3, 0, new ViewGroup.LayoutParams(-1, -1));
                ((yy) n8VarI0.f10805f).l(iA, iA2, iMin, iMin2);
                f10Var.f7826a.J.H = false;
            }
            yy yyVar4 = (yy) n8VarI0.f10805f;
            if (yyVar4 != null) {
                b(yyVar4, map);
                return;
            }
            return;
        }
        m10 m10VarZzh = u00Var.zzh();
        if (m10VarZzh != null) {
            if (str.equals("timeupdate")) {
                String str6 = (String) map.get("currentTime");
                if (str6 == null) {
                    a8.m.f("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    float f10 = Float.parseFloat(str6);
                    synchronized (m10VarZzh.f10430b) {
                        m10VarZzh.F = f10;
                    }
                    return;
                } catch (NumberFormatException unused4) {
                    a8.m.f("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                    return;
                }
            }
            if (str.equals("skip")) {
                synchronized (m10VarZzh.f10430b) {
                    z2 = m10VarZzh.D;
                    i10 = m10VarZzh.f10433e;
                    m10VarZzh.f10433e = 3;
                }
                ky.f9968f.execute(new l10(m10VarZzh, i10, 3, z2, z2));
                return;
            }
        }
        yy yyVar5 = (yy) n8VarI0.f10805f;
        if (yyVar5 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            u00Var.c("onVideoEvent", map5);
            return;
        }
        if (str.equals("click")) {
            Context context2 = u00Var.getContext();
            int iA5 = a(context2, map, "x", 0);
            float fA = a(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iA5, fA, 0);
            vy vyVar2 = yyVar5.C;
            if (vyVar2 != null) {
                vyVar2.dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
            return;
        }
        if (str.equals("currentTime")) {
            String str7 = (String) map.get("time");
            if (str7 == null) {
                a8.m.f("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                int i13 = (int) (Float.parseFloat(str7) * 1000.0f);
                vy vyVar3 = yyVar5.C;
                if (vyVar3 == null) {
                    return;
                }
                vyVar3.q(i13);
                return;
            } catch (NumberFormatException unused5) {
                a8.m.f("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                return;
            }
        }
        if (str.equals("hide")) {
            yyVar5.setVisibility(4);
            return;
        }
        if (str.equals("remove")) {
            yyVar5.setVisibility(8);
            return;
        }
        if (str.equals("load")) {
            vy vyVar4 = yyVar5.C;
            if (vyVar4 == null) {
                return;
            }
            if (TextUtils.isEmpty(yyVar5.J)) {
                yyVar5.c("no_src", new String[0]);
                return;
            } else {
                vyVar4.A(yyVar5.J, yyVar5.K, numValueOf2);
                return;
            }
        }
        if (str.equals("loadControl")) {
            b(yyVar5, map);
            return;
        }
        if (str.equals("muted")) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                vy vyVar5 = yyVar5.C;
                if (vyVar5 == null) {
                    return;
                }
                gz gzVar = vyVar5.f14007b;
                gzVar.f8459e = true;
                gzVar.a();
                vyVar5.a();
                return;
            }
            vy vyVar6 = yyVar5.C;
            if (vyVar6 == null) {
                return;
            }
            gz gzVar2 = vyVar6.f14007b;
            gzVar2.f8459e = false;
            gzVar2.a();
            vyVar6.a();
            return;
        }
        if (str.equals("pause")) {
            vy vyVar7 = yyVar5.C;
            if (vyVar7 == null) {
                return;
            }
            vyVar7.n();
            return;
        }
        if (str.equals("play")) {
            vy vyVar8 = yyVar5.C;
            if (vyVar8 == null) {
                return;
            }
            vyVar8.m();
            return;
        }
        if (str.equals("show")) {
            yyVar5.setVisibility(0);
            return;
        }
        if (!str.equals("src")) {
            if (str.equals("touchMove")) {
                Context context3 = u00Var.getContext();
                int iA6 = a(context3, map, "dx", 0);
                int iA7 = a(context3, map, "dy", 0);
                float f11 = iA6;
                float f12 = iA7;
                vy vyVar9 = yyVar5.C;
                if (vyVar9 != null) {
                    vyVar9.r(f11, f12);
                }
                if (this.f11444a) {
                    return;
                }
                u00Var.zzl();
                this.f11444a = true;
                return;
            }
            if (!str.equals("volume")) {
                if (str.equals("watermark")) {
                    yyVar5.a();
                    return;
                } else {
                    a8.m.f("Unknown video action: ".concat(str));
                    return;
                }
            }
            String str8 = (String) map.get("volume");
            if (str8 == null) {
                a8.m.f("Level parameter missing from volume video GMSG.");
                return;
            }
            try {
                float f13 = Float.parseFloat(str8);
                vy vyVar10 = yyVar5.C;
                if (vyVar10 == null) {
                    return;
                }
                gz gzVar3 = vyVar10.f14007b;
                gzVar3.f8460f = f13;
                gzVar3.a();
                vyVar10.a();
                return;
            } catch (NumberFormatException unused6) {
                a8.m.f("Could not parse volume parameter from volume video GMSG: ".concat(str8));
                return;
            }
        }
        String str9 = (String) map.get("src");
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.U2)).booleanValue() && TextUtils.isEmpty(str9)) {
            a8.m.f("Src parameter missing from src video GMSG.");
            return;
        }
        if (map.containsKey("periodicReportIntervalMs")) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
            } catch (NumberFormatException unused7) {
                a8.m.f("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        String[] strArr = {str9};
        String str10 = (String) map.get("demuxed");
        if (str10 != null) {
            try {
                JSONArray jSONArray = new JSONArray(str10);
                ArrayList arrayList = new ArrayList();
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    String string2 = jSONArray.getString(i14);
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.U2)).booleanValue() || !TextUtils.isEmpty(string2)) {
                        arrayList.add(string2);
                    }
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.U2)).booleanValue() && arrayList.isEmpty()) {
                    StringBuilder sb5 = new StringBuilder(str10.length() + 41);
                    sb5.append("All demuxed URLs are empty for playback: ");
                    sb5.append(str10);
                    a8.m.f(sb5.toString());
                    return;
                }
                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (JSONException unused8) {
                a8.m.f("Malformed demuxed URL list for playback: ".concat(str10));
                strArr = new String[]{str9};
            }
        }
        if (numValueOf != null) {
            u00Var.z0(numValueOf.intValue());
        }
        yyVar5.J = str9;
        yyVar5.K = strArr;
    }
}
