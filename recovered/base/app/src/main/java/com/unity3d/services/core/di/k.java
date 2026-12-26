package com.unity3d.services.core.di;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import cf.n5;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerService;
import com.unity3d.services.UnityAdsConstants;
import dd.a0;
import ef.p1;
import gf.l2;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import jh.p;
import kotlin.jvm.internal.m;
import l0.o0;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18891a;

    public /* synthetic */ k(int i4) {
        this.f18891a = i4;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, vf.d] */
    @Override // kg.a
    public final Object invoke() throws JSONException {
        Class<?> returnType;
        Object objI;
        Object objI2;
        hh.d[] dVarArr;
        switch (this.f18891a) {
            case 0:
                return ServiceProvider.initialize$lambda$246$lambda$188();
            case 1:
                p pVar = p.f25115a;
                return new jh.h(a0.f19525a);
            case 2:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.c(20L, timeUnit);
                builder.d(60L, timeUnit);
                return new OkHttpClient(builder);
            case 3:
                return Boolean.TRUE;
            case 4:
                List list = ServerService.f18777k0;
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 5:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 6:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 7:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 8:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 9:
                List list2 = p1.f21074a;
                return r.f34459a;
            case 10:
                return l0.p.M("", o0.f26392e);
            case 11:
                return new Handler(Looper.getMainLooper());
            case 12:
                Set set = l2.Q1;
                JSONObject jSONObjectPut = new JSONObject().put("code", qf.c.f(R.string.web_code, "Code")).put("go", "OK").put("wrong", qf.c.f(R.string.web_wrong, "Wrong code")).put("cmd", qf.c.f(R.string.web_cmd, "Command")).put("send", qf.c.f(R.string.t_9bc2575c39, "Send")).put("start", qf.c.f(R.string.t_952f375412, "Start")).put("stop", qf.c.f(R.string.t_9e253470c8, "Stop")).put("players", qf.c.f(R.string.t_392feef07c, "Players")).put("memory", qf.c.f(R.string.t_89c8a2851d, "Memory"));
                m.e(jSONObjectPut, "put(...)");
                String string = jSONObjectPut.toString();
                m.e(string, "toString(...)");
                return sg.r.V("<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n<title>McHost</title><style>\nbody{margin:0;background:#33363b;color:#eee;font:15px system-ui,sans-serif}main{max-width:900px;margin:0 auto;padding:16px}\nh1{font-size:22px;margin:0 0 12px;color:#6cc24a}.card{background:#000;padding:14px;margin-bottom:12px}\nbutton{background:#6cc24a;color:#0b1a05;border:0;padding:10px 16px;font-weight:700;font-size:15px;cursor:pointer}\nbutton.stop{background:#e5534b;color:#2a0a08}button.dim{background:#2a2d31;color:#eee}\ninput{background:#1f2226;color:#eee;border:1px solid #555;padding:10px;font-size:15px}\n#log{background:#000;height:52vh;overflow:auto;white-space:pre-wrap;font:13px ui-monospace,Consolas,monospace;padding:10px;margin:0}\n.row{display:flex;gap:8px;align-items:center;flex-wrap:wrap}.grow{flex:1}.gray{color:#a8a399}#err{color:#f47}\n</style></head><body><main><h1>McHost</h1>\n<div class=\"card row\" id=\"login\"><input id=\"code\" inputmode=\"numeric\" maxlength=\"6\" autocomplete=\"off\"><button id=\"go\"></button><span id=\"err\"></span></div>\n<div id=\"panel\" hidden><div class=\"card row\"><b id=\"name\" class=\"grow\"></b><span id=\"state\"></span><span id=\"stats\" class=\"gray\"></span>\n<button id=\"start\"></button><button id=\"stop\" class=\"stop\"></button></div>\n<pre id=\"log\"></pre><div class=\"card row\"><input id=\"cmd\" class=\"grow\" autocomplete=\"off\"><button id=\"send\"></button></div></div>\n</main><script>\nvar L=__LABELS__,code='',after=0,$=function(i){return document.getElementById(i)};\n$('code').placeholder=L.code;$('go').textContent=L.go;$('start').textContent=L.start;$('stop').textContent=L.stop;$('send').textContent=L.send;$('cmd').placeholder=L.cmd;\nfunction api(p,b){b=b||{};b.code=code;return fetch('/api/'+p,{method:'POST',body:JSON.stringify(b)}).then(function(r){if(r.status==403)throw 0;return r.json()})}\nfunction tick(){api('state',{after:after}).then(function(s){$('login').hidden=true;$('panel').hidden=false;$('name').textContent=s.name;$('state').textContent=s.state;\n$('stats').textContent=s.running?(L.players+': '+s.players+' · '+L.memory+': '+s.ram+' MB'):'';\nvar log=$('log'),end=log.scrollTop+log.clientHeight>=log.scrollHeight-30;s.lines.forEach(function(l){log.appendChild(document.createTextNode(l.t+'\\n'));after=l.id});\nif(end)log.scrollTop=log.scrollHeight;setTimeout(tick,2000)}).catch(function(e){if(e===0){$('panel').hidden=true;$('login').hidden=false;$('err').textContent=L.wrong}else setTimeout(tick,4000)})}\n$('go').onclick=function(){code=$('code').value.trim();$('err').textContent='';tick()};$('code').onkeydown=function(e){if(e.key=='Enter')$('go').onclick()};\nfunction send(){var c=$('cmd').value.trim();if(c){api('cmd',{cmd:c});$('cmd').value=''}}$('send').onclick=send;$('cmd').onkeydown=function(e){if(e.key=='Enter')send()};\n$('start').onclick=function(){api('start')};$('stop').onclick=function(){api('stop')};\n</script></body></html>", "__LABELS__", sg.r.V(string, "</", "<\\/"));
            case 13:
                return l0.p.M("", o0.f26392e);
            case 14:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 15:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 16:
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.sr_still_starting);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    String str = (String) (objI instanceof vf.h ? null : objI);
                    if (str != null) {
                        return str;
                    }
                    break;
                }
                return "The server is still starting. On some phones the first start takes a few minutes, so please wait.";
            case 17:
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.mp_still_loading);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 != null) {
                        return str2;
                    }
                    break;
                }
                return "The server is still loading. A big modpack can take up to 20 minutes the first time.";
            case 18:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 19:
                return l0.p.M(Boolean.TRUE, o0.f26392e);
            case 20:
                return l0.p.M("", o0.f26392e);
            case 21:
                return l0.p.M("", o0.f26392e);
            case 22:
                return l0.p.M(null, o0.f26392e);
            case 23:
                return l0.p.M(Boolean.FALSE, o0.f26392e);
            case 24:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 25:
                try {
                    Method method = (Method) i5.c.f23634d.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 26:
                return new jf.i(jf.d.f25020c, false);
            case 27:
                ArrayList arrayList = new ArrayList(0);
                ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
                return (arrayList2 == null || (dVarArr = (hh.d[]) arrayList2.toArray(new hh.d[0])) == null) ? jh.k.f25097a : dVarArr;
            case 28:
                return l0.p.M(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), o0.f26392e);
            default:
                return l0.p.M(Boolean.TRUE, o0.f26392e);
        }
    }

    public /* synthetic */ k(jh.m mVar) {
        this.f18891a = 27;
    }
}
