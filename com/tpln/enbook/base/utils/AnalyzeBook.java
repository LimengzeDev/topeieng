package com.tpln.enbook.base.utils;

import java.util.Map;

public class AnalyzeBook {
    public static final String IMG_TAG = "%img%#";
    public static final String PART_TAG = "#######";
    public static final String SUBTITLE_TAG = "##%subtitle%";
    public static final String TITLE_TAG = "#%title%#";
    public static final String fileTitle = "/home/iread/iread/";
    public String mStrTitle;
    public int mi_SenCount;
    public int mi_WordCount;
    private Map<String, Integer> wordMap;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private int analyze(java.io.BufferedReader r3) {
        /*
        r2 = this;
        r0 = 0;	 Catch:{ Exception -> 0x0018 }
        return r0;	 Catch:{ Exception -> 0x0018 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.AnalyzeBook.analyze(java.io.BufferedReader):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private int analyze(java.lang.String r5) {
        /*
        r4 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x0057, all -> 0x003e }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.AnalyzeBook.analyze(java.lang.String):int");
    }

    public static boolean ayBook(String str) {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private int getMp3Num(java.lang.String r4) {
        /*
        r3 = this;
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x003c }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.AnalyzeBook.getMp3Num(java.lang.String):int");
    }

    private int getWordNum(String str) {
        return 0;
    }

    private void runSen(String str) {
    }
}