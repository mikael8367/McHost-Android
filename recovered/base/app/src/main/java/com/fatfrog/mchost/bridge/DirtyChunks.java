package com.fatfrog.mchost.bridge;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/DirtyChunks.class */
final class DirtyChunks {
    private final int limit;
    private final long debounce;
    private final LinkedHashMap<Long, Long> pending;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [a.a, int, java.util.LinkedHashMap, java.util.LinkedHashMap<java.lang.Long, java.lang.Long>] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 ??, still in use, count: 3, list:
          (r1v0 ?? I:int) from 0x0009: INVOKE 
          (r1v0 ?? I:a.a)
          (r1v0 ?? I:int)
          (r4v0 'this' com.fatfrog.mchost.bridge.DirtyChunks A[D('this' com.fatfrog.mchost.bridge.DirtyChunks), IMMUTABLE_TYPE, THIS])
         SUPER call: a.a.j(int, l0.o):g1.b A[MD:(int, l0.o):g1.b throws java.lang.Throwable (m)] (LINE:9)
          (r1v0 ?? I:java.util.LinkedHashMap<java.lang.Long, java.lang.Long>) from 0x000c: IPUT 
          (r1v0 ?? I:java.util.LinkedHashMap<java.lang.Long, java.lang.Long>)
          (r4v0 'this' com.fatfrog.mchost.bridge.DirtyChunks A[D('this' com.fatfrog.mchost.bridge.DirtyChunks), IMMUTABLE_TYPE, THIS])
         (LINE:9) com.fatfrog.mchost.bridge.DirtyChunks.pending java.util.LinkedHashMap
          (r1v0 ?? I:a.a) from 0x0009: INVOKE 
          (r1v0 ?? I:a.a)
          (r1v0 ?? I:int)
          (r4v0 'this' com.fatfrog.mchost.bridge.DirtyChunks A[D('this' com.fatfrog.mchost.bridge.DirtyChunks), IMMUTABLE_TYPE, THIS])
         SUPER call: a.a.j(int, l0.o):g1.b A[MD:(int, l0.o):g1.b throws java.lang.Throwable (m)] (LINE:9)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    DirtyChunks(java.lang.Object r5, ag.c r6) {
        /*
            r4 = this;
            r0 = r4
            super/*a.a*/.b(r4, r0)
            r0 = r4
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r2 = r1
            super/*a.a*/.j(r1, r0)
            r0.pending = r1
            r0 = r4
            r1 = r5
            r0.limit = r1
            r0 = r4
            r1 = r6
            r0.debounce = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.DirtyChunks.create(java.lang.Object, ag.c):ag.c");
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0024: MOVE (r2 I:??[long, double]) = (r8 I:??[long, double] A[D('now' long)]), block:B:6:0x001c */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 ??, still in use, count: 1, list:
          (r0v2 ?? I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) from 0x000b: IF  (r0v2 ?? I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) != (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:6:0x001c
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1413)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:110)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    java.lang.Object invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 ??, still in use, count: 1, list:
          (r0v2 ?? I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) from 0x000b: IF  (r0v2 ?? I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) != (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:6:0x001c
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1413)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:110)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 ??, still in use, count: 3, list:
          (r0v2 ?? I:bf.l0) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
          (r0v2 ?? I:kg.c) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
          (r0v2 ?? I:ag.c) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1413)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1424)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1468)
        	at jadx.core.dex.visitors.ConstructorVisitor.removeAssignChain(ConstructorVisitor.java:243)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:93)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    java.lang.Object invokeSuspend(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 ??, still in use, count: 3, list:
          (r0v2 ?? I:bf.l0) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
          (r0v2 ?? I:kg.c) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
          (r0v2 ?? I:ag.c) from CONSTRUCTOR (r0v2 ?? I:bf.l0), (r0v2 ?? I:kg.c), (r0v2 ?? I:ag.c) call: a0.k.<init>(bf.l0, kg.c, ag.c):void type: CONSTRUCTOR
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1413)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1424)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1468)
        	at jadx.core.dex.visitors.ConstructorVisitor.removeAssignChain(ConstructorVisitor.java:243)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:93)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
        java.lang.ArrayIndexOutOfBoundsException
        */
    /* JADX INFO: renamed from: <init>, reason: not valid java name */
    void m6init(com.google.android.recaptcha.internal.zzja r3, com.google.android.recaptcha.internal.zzen r4, ag.c r5) {
        /*
            r2 = this;
            r0 = r2
            java.util.LinkedHashMap<java.lang.Long, java.lang.Long> r0 = r0.pending
            java.lang.Object r0 = r0.invoke()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.DirtyChunks.m6init(com.google.android.recaptcha.internal.zzja, com.google.android.recaptcha.internal.zzen, ag.c):void");
    }

    /*  JADX ERROR: ArrayIndexOutOfBoundsException in pass: SSATransform
        java.lang.ArrayIndexOutOfBoundsException
        */
    ag.c create(java.lang.Object r3, ag.c r4) {
        /*
            r2 = this;
            r0 = r2
            java.util.LinkedHashMap<java.lang.Long, java.lang.Long> r0 = r0.pending
            r0.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fatfrog.mchost.bridge.DirtyChunks.create(java.lang.Object, ag.c):ag.c");
    }
}
