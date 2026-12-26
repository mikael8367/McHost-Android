package com.fatfrog.mchost.bridge;

import android.view.View;
import java.util.ArrayDeque;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/GraveBook.class */
final class GraveBook {
    static final long TTL_MS = 2700000;
    static final int MAX = 64;
    private static final String SECTION = String.valueOf((char) 167);
    private final ArrayDeque<Grave> graves = new ArrayDeque<>();

    GraveBook() {
    }

    /* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/GraveBook$Grave.class */
    static final class Grave extends Record {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final String f5827id;
        private final String player;
        private final String name;
        private final String world;
        private final String environment;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final double f5828x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final double f5829y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final double f5830z;
        private final long time;
        private final String message;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x0020: MOVE (r1 I:??[long, double]) = (r10 I:??[long, double] A[D('x' double)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x0026: MOVE (r1 I:??[long, double]) = (r12 I:??[long, double] A[D('y' double)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 14, insn: 0x002c: MOVE (r1 I:??[long, double]) = (r14 I:??[long, double] A[D('z' double)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 16, insn: 0x0032: MOVE (r1 I:??[long, double]) = (r16 I:??[long, double] A[D('time' long)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 18, insn: 0x0038: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('message' java.lang.String)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 6, insn: 0x000a: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('player' java.lang.String)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x000f: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('name' java.lang.String)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0014: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('world' java.lang.String)]), block:B:2:0x0000 */
        /* JADX WARN: Not initialized variable reg: 9, insn: 0x001a: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('environment' java.lang.String)]), block:B:2:0x0000 */
        Grave(View view) {
            String player;
            String name;
            String world;
            String environment;
            double x3;
            double y2;
            double z2;
            long time;
            String message;
            super/*a.a*/.d(this, this);
            this.f5827id = view;
            this.player = player;
            this.name = name;
            this.world = world;
            this.environment = environment;
            this.f5828x = x3;
            this.f5829y = y2;
            this.f5830z = z2;
            this.time = time;
            this.message = message;
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public final void o(android.view.View r3, android.graphics.Matrix r4) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = call_site(
                    {METHOD_HANDLE: INVOKE_STATIC: Ljava/lang/runtime/ObjectMethods;->bootstrap(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;}
                    {STRING: "toString"}
                    {METHOD_TYPE: (Lcom/fatfrog/mchost/bridge/GraveBook$Grave;)Ljava/lang/String;}
                    {TYPE: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;}
                    {STRING: "id;player;name;world;environment;x;y;z;time;message"}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->id:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->player:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->name:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->world:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->environment:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->x:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->y:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->z:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->time:J}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->message:Ljava/lang/String;}
                ).invoke(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.o(android.view.View, android.graphics.Matrix):void");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public final void p(javax.net.ssl.SSLParameters r3, java.lang.String[] r4) {
            /*
                r2 = this;
                r0 = r2
                int r0 = call_site(
                    {METHOD_HANDLE: INVOKE_STATIC: Ljava/lang/runtime/ObjectMethods;->bootstrap(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;}
                    {STRING: "hashCode"}
                    {METHOD_TYPE: (Lcom/fatfrog/mchost/bridge/GraveBook$Grave;)I}
                    {TYPE: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;}
                    {STRING: "id;player;name;world;environment;x;y;z;time;message"}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->id:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->player:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->name:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->world:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->environment:Ljava/lang/String;}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->x:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->y:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->z:D}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->time:J}
                    {METHOD_HANDLE: STATIC_PUT: Lcom/fatfrog/mchost/bridge/GraveBook$Grave;->message:Ljava/lang/String;}
                ).invoke(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.p(javax.net.ssl.SSLParameters, java.lang.String[]):void");
        }

        public final void q(SSLSocket sSLSocket) {
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public void r(q2.u r3, java.util.ArrayList r4) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.f5827id
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.r(q2.u, java.util.ArrayList):void");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public boolean s(android.graphics.RenderNode r3) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.player
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.s(android.graphics.RenderNode):boolean");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public boolean t(android.graphics.RenderNode r3, int r4, int r5, int r6, int r7) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.name
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.t(android.graphics.RenderNode, int, int, int, int):boolean");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public boolean u(android.widget.TextView r3) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.world
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.u(android.widget.TextView):boolean");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public boolean v(javax.net.ssl.SSLSocket r3) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.environment
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.v(javax.net.ssl.SSLSocket):boolean");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public float w(android.view.MotionEvent r4, int r5) {
            /*
                r3 = this;
                r0 = r3
                double r0 = r0.f5828x
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.w(android.view.MotionEvent, int):float");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public int x(android.graphics.RenderNode r4) {
            /*
                r3 = this;
                r0 = r3
                double r0 = r0.f5829y
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.x(android.graphics.RenderNode):int");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public void y(android.graphics.RenderNode r4) {
            /*
                r3 = this;
                r0 = r3
                double r0 = r0.f5830z
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.y(android.graphics.RenderNode):void");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        public void z(android.graphics.RenderNode r4, float r5) {
            /*
                r3 = this;
                r0 = r3
                long r0 = r0.time
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.z(android.graphics.RenderNode, float):void");
        }

        /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
            java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
            	at jadx.core.dex.visitors.ssa.RenameState.startVar(RenameState.java:58)
            	at jadx.core.dex.visitors.ssa.RenameState.init(RenameState.java:28)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:123)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:57)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
            */
        /* JADX INFO: renamed from: <init>, reason: not valid java name */
        public void m8init(boolean r3, boolean r4, t0.a r5, int r6) {
            /*
                r2 = this;
                r0 = r2
                java.lang.String r0 = r0.message
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.GraveBook.Grave.m8init(boolean, boolean, t0.a, int):void");
        }
    }

    synchronized void add(Grave grave, long now) {
        prune(now);
        if (now - grave.time() >= TTL_MS) {
            return;
        }
        this.graves.addLast(grave);
        while (this.graves.size() > 64) {
            this.graves.removeFirst();
        }
    }

    synchronized boolean prune(long now) {
        return this.graves.removeIf(g3 -> {
            return now - g3.time() >= TTL_MS || g3.time() > now + 60000;
        });
    }

    synchronized List<Grave> active(long now) {
        prune(now);
        return List.copyOf(this.graves);
    }

    synchronized String toJson(long now) {
        StringBuilder out = new StringBuilder("{\"protocol\":1,\"graves\":[");
        boolean first = true;
        for (Grave g3 : active(now)) {
            if (!first) {
                out.append(',');
            }
            first = false;
            out.append("{\"id\":").append(quote(g3.id())).append(",\"player\":").append(quote(g3.player())).append(",\"name\":").append(quote(g3.name())).append(",\"world\":").append(quote(g3.world())).append(",\"environment\":").append(quote(g3.environment())).append(",\"x\":").append(g3.x()).append(",\"y\":").append(g3.y()).append(",\"z\":").append(g3.z()).append(",\"time\":").append(g3.time()).append(",\"message\":").append(quote(g3.message())).append('}');
        }
        return out.append("]}").toString();
    }

    static double round(double value) {
        return Math.round(value * 10.0d) / 10.0d;
    }

    static String clip(String text, int max) {
        if (text == null) {
            return "";
        }
        String clean = text.replaceAll(SECTION + ".", "").replaceAll("\\p{Cntrl}", " ").trim();
        return clean.length() <= max ? clean : clean.substring(0, max);
    }

    private static String quote(String text) {
        StringBuilder out = new StringBuilder("\"");
        for (char c10 : text.toCharArray()) {
            switch (c10) {
                case '\"':
                    out.append("\\\"");
                    break;
                case '\\':
                    out.append("\\\\");
                    break;
                default:
                    if (c10 < ' ') {
                        out.append(String.format("\\u%04x", Integer.valueOf(c10)));
                    } else {
                        out.append(c10);
                    }
                    break;
            }
        }
        return out.append('\"').toString();
    }
}
