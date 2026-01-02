package org.kubearchitect.ide.contentassist.antlr.internal;

// Hack: Use our own Lexer superclass by means of import. 
// Currently there is no other way to specify the superclass for the lexer.
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.Lexer;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalKubeArchitectLexer extends Lexer {
    public static final int RULE_BOOLEAN=7;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=8;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=9;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=10;
    public static final int RULE_ANY_OTHER=11;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators

    public InternalKubeArchitectLexer() {;} 
    public InternalKubeArchitectLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public InternalKubeArchitectLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);

    }
    public String getGrammarFileName() { return "InternalKubeArchitect.g"; }

    // $ANTLR start "T__12"
    public final void mT__12() throws RecognitionException {
        try {
            int _type = T__12;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:11:7: ( 'ClusterIP' )
            // InternalKubeArchitect.g:11:9: 'ClusterIP'
            {
            match("ClusterIP"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__12"

    // $ANTLR start "T__13"
    public final void mT__13() throws RecognitionException {
        try {
            int _type = T__13;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:12:7: ( 'NodePort' )
            // InternalKubeArchitect.g:12:9: 'NodePort'
            {
            match("NodePort"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__13"

    // $ANTLR start "T__14"
    public final void mT__14() throws RecognitionException {
        try {
            int _type = T__14;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:13:7: ( 'LoadBalancer' )
            // InternalKubeArchitect.g:13:9: 'LoadBalancer'
            {
            match("LoadBalancer"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__14"

    // $ANTLR start "T__15"
    public final void mT__15() throws RecognitionException {
        try {
            int _type = T__15;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:14:7: ( 'app' )
            // InternalKubeArchitect.g:14:9: 'app'
            {
            match("app"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__15"

    // $ANTLR start "T__16"
    public final void mT__16() throws RecognitionException {
        try {
            int _type = T__16;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:15:7: ( '{' )
            // InternalKubeArchitect.g:15:9: '{'
            {
            match('{'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__16"

    // $ANTLR start "T__17"
    public final void mT__17() throws RecognitionException {
        try {
            int _type = T__17;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:16:7: ( '}' )
            // InternalKubeArchitect.g:16:9: '}'
            {
            match('}'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__17"

    // $ANTLR start "T__18"
    public final void mT__18() throws RecognitionException {
        try {
            int _type = T__18;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:17:7: ( 'label' )
            // InternalKubeArchitect.g:17:9: 'label'
            {
            match("label"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__18"

    // $ANTLR start "T__19"
    public final void mT__19() throws RecognitionException {
        try {
            int _type = T__19;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:18:7: ( '=' )
            // InternalKubeArchitect.g:18:9: '='
            {
            match('='); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__19"

    // $ANTLR start "T__20"
    public final void mT__20() throws RecognitionException {
        try {
            int _type = T__20;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:19:7: ( 'deployment' )
            // InternalKubeArchitect.g:19:9: 'deployment'
            {
            match("deployment"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__20"

    // $ANTLR start "T__21"
    public final void mT__21() throws RecognitionException {
        try {
            int _type = T__21;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:20:7: ( 'image' )
            // InternalKubeArchitect.g:20:9: 'image'
            {
            match("image"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__21"

    // $ANTLR start "T__22"
    public final void mT__22() throws RecognitionException {
        try {
            int _type = T__22;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:21:7: ( 'replicas' )
            // InternalKubeArchitect.g:21:9: 'replicas'
            {
            match("replicas"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__22"

    // $ANTLR start "T__23"
    public final void mT__23() throws RecognitionException {
        try {
            int _type = T__23;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:22:7: ( 'stateful' )
            // InternalKubeArchitect.g:22:9: 'stateful'
            {
            match("stateful"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__23"

    // $ANTLR start "T__24"
    public final void mT__24() throws RecognitionException {
        try {
            int _type = T__24;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:23:7: ( 'storage' )
            // InternalKubeArchitect.g:23:9: 'storage'
            {
            match("storage"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__24"

    // $ANTLR start "T__25"
    public final void mT__25() throws RecognitionException {
        try {
            int _type = T__25;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:24:7: ( 'container' )
            // InternalKubeArchitect.g:24:9: 'container'
            {
            match("container"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__25"

    // $ANTLR start "T__26"
    public final void mT__26() throws RecognitionException {
        try {
            int _type = T__26;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:25:7: ( 'port' )
            // InternalKubeArchitect.g:25:9: 'port'
            {
            match("port"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__26"

    // $ANTLR start "T__27"
    public final void mT__27() throws RecognitionException {
        try {
            int _type = T__27;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:26:7: ( 'service' )
            // InternalKubeArchitect.g:26:9: 'service'
            {
            match("service"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__27"

    // $ANTLR start "T__28"
    public final void mT__28() throws RecognitionException {
        try {
            int _type = T__28;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:27:7: ( 'type' )
            // InternalKubeArchitect.g:27:9: 'type'
            {
            match("type"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__28"

    // $ANTLR start "T__29"
    public final void mT__29() throws RecognitionException {
        try {
            int _type = T__29;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:28:7: ( 'resources' )
            // InternalKubeArchitect.g:28:9: 'resources'
            {
            match("resources"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__29"

    // $ANTLR start "T__30"
    public final void mT__30() throws RecognitionException {
        try {
            int _type = T__30;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:29:7: ( 'cpu' )
            // InternalKubeArchitect.g:29:9: 'cpu'
            {
            match("cpu"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__30"

    // $ANTLR start "T__31"
    public final void mT__31() throws RecognitionException {
        try {
            int _type = T__31;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:30:7: ( 'mem' )
            // InternalKubeArchitect.g:30:9: 'mem'
            {
            match("mem"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__31"

    // $ANTLR start "T__32"
    public final void mT__32() throws RecognitionException {
        try {
            int _type = T__32;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:31:7: ( 'hpa' )
            // InternalKubeArchitect.g:31:9: 'hpa'
            {
            match("hpa"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__32"

    // $ANTLR start "T__33"
    public final void mT__33() throws RecognitionException {
        try {
            int _type = T__33;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:32:7: ( 'min' )
            // InternalKubeArchitect.g:32:9: 'min'
            {
            match("min"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__33"

    // $ANTLR start "T__34"
    public final void mT__34() throws RecognitionException {
        try {
            int _type = T__34;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:33:7: ( 'max' )
            // InternalKubeArchitect.g:33:9: 'max'
            {
            match("max"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__34"

    // $ANTLR start "T__35"
    public final void mT__35() throws RecognitionException {
        try {
            int _type = T__35;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:34:7: ( 'cpuPercent' )
            // InternalKubeArchitect.g:34:9: 'cpuPercent'
            {
            match("cpuPercent"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__35"

    // $ANTLR start "T__36"
    public final void mT__36() throws RecognitionException {
        try {
            int _type = T__36;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:35:7: ( 'ingress' )
            // InternalKubeArchitect.g:35:9: 'ingress'
            {
            match("ingress"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__36"

    // $ANTLR start "T__37"
    public final void mT__37() throws RecognitionException {
        try {
            int _type = T__37;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:36:7: ( 'host' )
            // InternalKubeArchitect.g:36:9: 'host'
            {
            match("host"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__37"

    // $ANTLR start "T__38"
    public final void mT__38() throws RecognitionException {
        try {
            int _type = T__38;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:37:7: ( 'tls' )
            // InternalKubeArchitect.g:37:9: 'tls'
            {
            match("tls"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__38"

    // $ANTLR start "T__39"
    public final void mT__39() throws RecognitionException {
        try {
            int _type = T__39;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:38:7: ( 'secretRef' )
            // InternalKubeArchitect.g:38:9: 'secretRef'
            {
            match("secretRef"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__39"

    // $ANTLR start "T__40"
    public final void mT__40() throws RecognitionException {
        try {
            int _type = T__40;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:39:7: ( 'secretName:' )
            // InternalKubeArchitect.g:39:9: 'secretName:'
            {
            match("secretName:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__40"

    // $ANTLR start "T__41"
    public final void mT__41() throws RecognitionException {
        try {
            int _type = T__41;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:40:7: ( 'key:' )
            // InternalKubeArchitect.g:40:9: 'key:'
            {
            match("key:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__41"

    // $ANTLR start "T__42"
    public final void mT__42() throws RecognitionException {
        try {
            int _type = T__42;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:41:7: ( 'configMapRef' )
            // InternalKubeArchitect.g:41:9: 'configMapRef'
            {
            match("configMapRef"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__42"

    // $ANTLR start "T__43"
    public final void mT__43() throws RecognitionException {
        try {
            int _type = T__43;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:42:7: ( 'configName:' )
            // InternalKubeArchitect.g:42:9: 'configName:'
            {
            match("configName:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "T__43"

    // $ANTLR start "RULE_BOOLEAN"
    public final void mRULE_BOOLEAN() throws RecognitionException {
        try {
            int _type = RULE_BOOLEAN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3239:14: ( ( 'true' | 'false' ) )
            // InternalKubeArchitect.g:3239:16: ( 'true' | 'false' )
            {
            // InternalKubeArchitect.g:3239:16: ( 'true' | 'false' )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0=='t') ) {
                alt1=1;
            }
            else if ( (LA1_0=='f') ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalKubeArchitect.g:3239:17: 'true'
                    {
                    match("true"); 


                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:3239:24: 'false'
                    {
                    match("false"); 


                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_BOOLEAN"

    // $ANTLR start "RULE_ID"
    public final void mRULE_ID() throws RecognitionException {
        try {
            int _type = RULE_ID;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3241:9: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' | '-' )* )
            // InternalKubeArchitect.g:3241:11: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' | '-' )*
            {
            if ( (input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}

            // InternalKubeArchitect.g:3241:35: ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' | '-' )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0=='-'||(LA2_0>='0' && LA2_0<='9')||(LA2_0>='A' && LA2_0<='Z')||LA2_0=='_'||(LA2_0>='a' && LA2_0<='z')) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalKubeArchitect.g:
            	    {
            	    if ( input.LA(1)=='-'||(input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ID"

    // $ANTLR start "RULE_INT"
    public final void mRULE_INT() throws RecognitionException {
        try {
            int _type = RULE_INT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3243:10: ( ( '0' .. '9' )+ )
            // InternalKubeArchitect.g:3243:12: ( '0' .. '9' )+
            {
            // InternalKubeArchitect.g:3243:12: ( '0' .. '9' )+
            int cnt3=0;
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( ((LA3_0>='0' && LA3_0<='9')) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalKubeArchitect.g:3243:13: '0' .. '9'
            	    {
            	    matchRange('0','9'); 

            	    }
            	    break;

            	default :
            	    if ( cnt3 >= 1 ) break loop3;
                        EarlyExitException eee =
                            new EarlyExitException(3, input);
                        throw eee;
                }
                cnt3++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_INT"

    // $ANTLR start "RULE_STRING"
    public final void mRULE_STRING() throws RecognitionException {
        try {
            int _type = RULE_STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3245:13: ( ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' ) )
            // InternalKubeArchitect.g:3245:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            {
            // InternalKubeArchitect.g:3245:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0=='\"') ) {
                alt6=1;
            }
            else if ( (LA6_0=='\'') ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalKubeArchitect.g:3245:16: '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"'
                    {
                    match('\"'); 
                    // InternalKubeArchitect.g:3245:20: ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )*
                    loop4:
                    do {
                        int alt4=3;
                        int LA4_0 = input.LA(1);

                        if ( (LA4_0=='\\') ) {
                            alt4=1;
                        }
                        else if ( ((LA4_0>='\u0000' && LA4_0<='!')||(LA4_0>='#' && LA4_0<='[')||(LA4_0>=']' && LA4_0<='\uFFFF')) ) {
                            alt4=2;
                        }


                        switch (alt4) {
                    	case 1 :
                    	    // InternalKubeArchitect.g:3245:21: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalKubeArchitect.g:3245:28: ~ ( ( '\\\\' | '\"' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='!')||(input.LA(1)>='#' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop4;
                        }
                    } while (true);

                    match('\"'); 

                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:3245:48: '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\''
                    {
                    match('\''); 
                    // InternalKubeArchitect.g:3245:53: ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )*
                    loop5:
                    do {
                        int alt5=3;
                        int LA5_0 = input.LA(1);

                        if ( (LA5_0=='\\') ) {
                            alt5=1;
                        }
                        else if ( ((LA5_0>='\u0000' && LA5_0<='&')||(LA5_0>='(' && LA5_0<='[')||(LA5_0>=']' && LA5_0<='\uFFFF')) ) {
                            alt5=2;
                        }


                        switch (alt5) {
                    	case 1 :
                    	    // InternalKubeArchitect.g:3245:54: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalKubeArchitect.g:3245:61: ~ ( ( '\\\\' | '\\'' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='&')||(input.LA(1)>='(' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop5;
                        }
                    } while (true);

                    match('\''); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_STRING"

    // $ANTLR start "RULE_ML_COMMENT"
    public final void mRULE_ML_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_ML_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3247:17: ( '/*' ( options {greedy=false; } : . )* '*/' )
            // InternalKubeArchitect.g:3247:19: '/*' ( options {greedy=false; } : . )* '*/'
            {
            match("/*"); 

            // InternalKubeArchitect.g:3247:24: ( options {greedy=false; } : . )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0=='*') ) {
                    int LA7_1 = input.LA(2);

                    if ( (LA7_1=='/') ) {
                        alt7=2;
                    }
                    else if ( ((LA7_1>='\u0000' && LA7_1<='.')||(LA7_1>='0' && LA7_1<='\uFFFF')) ) {
                        alt7=1;
                    }


                }
                else if ( ((LA7_0>='\u0000' && LA7_0<=')')||(LA7_0>='+' && LA7_0<='\uFFFF')) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalKubeArchitect.g:3247:52: .
            	    {
            	    matchAny(); 

            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            match("*/"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ML_COMMENT"

    // $ANTLR start "RULE_SL_COMMENT"
    public final void mRULE_SL_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_SL_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3249:17: ( '//' (~ ( ( '\\n' | '\\r' ) ) )* ( ( '\\r' )? '\\n' )? )
            // InternalKubeArchitect.g:3249:19: '//' (~ ( ( '\\n' | '\\r' ) ) )* ( ( '\\r' )? '\\n' )?
            {
            match("//"); 

            // InternalKubeArchitect.g:3249:24: (~ ( ( '\\n' | '\\r' ) ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( ((LA8_0>='\u0000' && LA8_0<='\t')||(LA8_0>='\u000B' && LA8_0<='\f')||(LA8_0>='\u000E' && LA8_0<='\uFFFF')) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalKubeArchitect.g:3249:24: ~ ( ( '\\n' | '\\r' ) )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='\t')||(input.LA(1)>='\u000B' && input.LA(1)<='\f')||(input.LA(1)>='\u000E' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            // InternalKubeArchitect.g:3249:40: ( ( '\\r' )? '\\n' )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0=='\n'||LA10_0=='\r') ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalKubeArchitect.g:3249:41: ( '\\r' )? '\\n'
                    {
                    // InternalKubeArchitect.g:3249:41: ( '\\r' )?
                    int alt9=2;
                    int LA9_0 = input.LA(1);

                    if ( (LA9_0=='\r') ) {
                        alt9=1;
                    }
                    switch (alt9) {
                        case 1 :
                            // InternalKubeArchitect.g:3249:41: '\\r'
                            {
                            match('\r'); 

                            }
                            break;

                    }

                    match('\n'); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_SL_COMMENT"

    // $ANTLR start "RULE_WS"
    public final void mRULE_WS() throws RecognitionException {
        try {
            int _type = RULE_WS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3251:9: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
            // InternalKubeArchitect.g:3251:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            {
            // InternalKubeArchitect.g:3251:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            int cnt11=0;
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( ((LA11_0>='\t' && LA11_0<='\n')||LA11_0=='\r'||LA11_0==' ') ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalKubeArchitect.g:
            	    {
            	    if ( (input.LA(1)>='\t' && input.LA(1)<='\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    if ( cnt11 >= 1 ) break loop11;
                        EarlyExitException eee =
                            new EarlyExitException(11, input);
                        throw eee;
                }
                cnt11++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_WS"

    // $ANTLR start "RULE_ANY_OTHER"
    public final void mRULE_ANY_OTHER() throws RecognitionException {
        try {
            int _type = RULE_ANY_OTHER;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalKubeArchitect.g:3253:16: ( . )
            // InternalKubeArchitect.g:3253:18: .
            {
            matchAny(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ANY_OTHER"

    public void mTokens() throws RecognitionException {
        // InternalKubeArchitect.g:1:8: ( T__12 | T__13 | T__14 | T__15 | T__16 | T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | T__25 | T__26 | T__27 | T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | RULE_BOOLEAN | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_SL_COMMENT | RULE_WS | RULE_ANY_OTHER )
        int alt12=40;
        alt12 = dfa12.predict(input);
        switch (alt12) {
            case 1 :
                // InternalKubeArchitect.g:1:10: T__12
                {
                mT__12(); 

                }
                break;
            case 2 :
                // InternalKubeArchitect.g:1:16: T__13
                {
                mT__13(); 

                }
                break;
            case 3 :
                // InternalKubeArchitect.g:1:22: T__14
                {
                mT__14(); 

                }
                break;
            case 4 :
                // InternalKubeArchitect.g:1:28: T__15
                {
                mT__15(); 

                }
                break;
            case 5 :
                // InternalKubeArchitect.g:1:34: T__16
                {
                mT__16(); 

                }
                break;
            case 6 :
                // InternalKubeArchitect.g:1:40: T__17
                {
                mT__17(); 

                }
                break;
            case 7 :
                // InternalKubeArchitect.g:1:46: T__18
                {
                mT__18(); 

                }
                break;
            case 8 :
                // InternalKubeArchitect.g:1:52: T__19
                {
                mT__19(); 

                }
                break;
            case 9 :
                // InternalKubeArchitect.g:1:58: T__20
                {
                mT__20(); 

                }
                break;
            case 10 :
                // InternalKubeArchitect.g:1:64: T__21
                {
                mT__21(); 

                }
                break;
            case 11 :
                // InternalKubeArchitect.g:1:70: T__22
                {
                mT__22(); 

                }
                break;
            case 12 :
                // InternalKubeArchitect.g:1:76: T__23
                {
                mT__23(); 

                }
                break;
            case 13 :
                // InternalKubeArchitect.g:1:82: T__24
                {
                mT__24(); 

                }
                break;
            case 14 :
                // InternalKubeArchitect.g:1:88: T__25
                {
                mT__25(); 

                }
                break;
            case 15 :
                // InternalKubeArchitect.g:1:94: T__26
                {
                mT__26(); 

                }
                break;
            case 16 :
                // InternalKubeArchitect.g:1:100: T__27
                {
                mT__27(); 

                }
                break;
            case 17 :
                // InternalKubeArchitect.g:1:106: T__28
                {
                mT__28(); 

                }
                break;
            case 18 :
                // InternalKubeArchitect.g:1:112: T__29
                {
                mT__29(); 

                }
                break;
            case 19 :
                // InternalKubeArchitect.g:1:118: T__30
                {
                mT__30(); 

                }
                break;
            case 20 :
                // InternalKubeArchitect.g:1:124: T__31
                {
                mT__31(); 

                }
                break;
            case 21 :
                // InternalKubeArchitect.g:1:130: T__32
                {
                mT__32(); 

                }
                break;
            case 22 :
                // InternalKubeArchitect.g:1:136: T__33
                {
                mT__33(); 

                }
                break;
            case 23 :
                // InternalKubeArchitect.g:1:142: T__34
                {
                mT__34(); 

                }
                break;
            case 24 :
                // InternalKubeArchitect.g:1:148: T__35
                {
                mT__35(); 

                }
                break;
            case 25 :
                // InternalKubeArchitect.g:1:154: T__36
                {
                mT__36(); 

                }
                break;
            case 26 :
                // InternalKubeArchitect.g:1:160: T__37
                {
                mT__37(); 

                }
                break;
            case 27 :
                // InternalKubeArchitect.g:1:166: T__38
                {
                mT__38(); 

                }
                break;
            case 28 :
                // InternalKubeArchitect.g:1:172: T__39
                {
                mT__39(); 

                }
                break;
            case 29 :
                // InternalKubeArchitect.g:1:178: T__40
                {
                mT__40(); 

                }
                break;
            case 30 :
                // InternalKubeArchitect.g:1:184: T__41
                {
                mT__41(); 

                }
                break;
            case 31 :
                // InternalKubeArchitect.g:1:190: T__42
                {
                mT__42(); 

                }
                break;
            case 32 :
                // InternalKubeArchitect.g:1:196: T__43
                {
                mT__43(); 

                }
                break;
            case 33 :
                // InternalKubeArchitect.g:1:202: RULE_BOOLEAN
                {
                mRULE_BOOLEAN(); 

                }
                break;
            case 34 :
                // InternalKubeArchitect.g:1:215: RULE_ID
                {
                mRULE_ID(); 

                }
                break;
            case 35 :
                // InternalKubeArchitect.g:1:223: RULE_INT
                {
                mRULE_INT(); 

                }
                break;
            case 36 :
                // InternalKubeArchitect.g:1:232: RULE_STRING
                {
                mRULE_STRING(); 

                }
                break;
            case 37 :
                // InternalKubeArchitect.g:1:244: RULE_ML_COMMENT
                {
                mRULE_ML_COMMENT(); 

                }
                break;
            case 38 :
                // InternalKubeArchitect.g:1:260: RULE_SL_COMMENT
                {
                mRULE_SL_COMMENT(); 

                }
                break;
            case 39 :
                // InternalKubeArchitect.g:1:276: RULE_WS
                {
                mRULE_WS(); 

                }
                break;
            case 40 :
                // InternalKubeArchitect.g:1:284: RULE_ANY_OTHER
                {
                mRULE_ANY_OTHER(); 

                }
                break;

        }

    }


    protected DFA12 dfa12 = new DFA12(this);
    static final String DFA12_eotS =
        "\1\uffff\4\34\2\uffff\1\34\1\uffff\13\34\2\uffff\3\32\2\uffff\1\34\1\uffff\3\34\2\uffff\1\34\1\uffff\23\34\5\uffff\3\34\1\132\13\34\1\150\2\34\1\153\1\34\1\155\1\156\1\157\1\160\6\34\1\uffff\15\34\1\uffff\1\u0084\1\u0085\1\uffff\1\u0086\4\uffff\1\u0087\1\uffff\4\34\1\u008c\1\34\1\u008e\12\34\4\uffff\1\u0086\3\34\1\uffff\1\34\1\uffff\16\34\1\u00ad\3\34\1\u00b1\1\u00b2\7\34\1\u00ba\2\34\1\uffff\1\u00bd\1\34\1\u00bf\2\uffff\6\34\1\u00c6\1\uffff\2\34\1\uffff\1\u00c9\1\uffff\1\u00ca\1\34\1\u00cc\3\34\1\uffff\1\34\1\u00d1\2\uffff\1\34\1\uffff\2\34\1\u00d5\1\34\2\uffff\1\34\2\uffff\1\u00d8\1\u00d9\2\uffff";
    static final String DFA12_eofS =
        "\u00da\uffff";
    static final String DFA12_minS =
        "\1\0\1\154\2\157\1\160\2\uffff\1\141\1\uffff\1\145\1\155\2\145\2\157\1\154\1\141\1\157\1\145\1\141\2\uffff\2\0\1\52\2\uffff\1\165\1\uffff\1\144\1\141\1\160\2\uffff\1\142\1\uffff\1\160\1\141\1\147\1\160\1\141\1\143\1\156\1\165\1\162\1\160\1\163\1\165\1\155\1\156\1\170\1\141\1\163\1\171\1\154\5\uffff\1\163\1\145\1\144\1\55\1\145\1\154\1\147\1\162\1\154\1\157\1\164\1\162\1\166\1\162\1\146\1\55\1\164\1\145\1\55\1\145\4\55\1\164\1\72\1\163\1\164\1\120\1\102\1\uffff\1\154\1\157\2\145\1\151\1\165\1\145\1\141\1\151\1\145\1\141\1\151\1\145\1\uffff\2\55\1\uffff\1\55\4\uffff\1\55\1\uffff\2\145\1\157\1\141\1\55\1\171\1\55\1\163\1\143\1\162\1\146\1\147\1\143\1\164\1\151\1\147\1\162\4\uffff\1\55\2\162\1\154\1\uffff\1\155\1\uffff\1\163\1\141\1\143\1\165\2\145\1\116\1\156\1\115\1\143\1\111\1\164\1\141\1\145\1\55\1\163\1\145\1\154\2\55\1\145\1\141\1\145\2\141\1\145\1\120\1\55\2\156\1\uffff\1\55\1\163\1\55\2\uffff\1\146\1\155\1\162\1\160\1\155\1\156\1\55\1\uffff\1\143\1\164\1\uffff\1\55\1\uffff\1\55\1\145\1\55\1\122\1\145\1\164\1\uffff\1\145\1\55\2\uffff\1\72\1\uffff\1\145\1\72\1\55\1\162\2\uffff\1\146\2\uffff\2\55\2\uffff";
    static final String DFA12_maxS =
        "\1\uffff\1\154\2\157\1\160\2\uffff\1\141\1\uffff\1\145\1\156\1\145\1\164\1\160\1\157\1\171\1\151\1\160\1\145\1\141\2\uffff\2\uffff\1\57\2\uffff\1\165\1\uffff\1\144\1\141\1\160\2\uffff\1\142\1\uffff\1\160\1\141\1\147\1\163\1\157\1\162\1\156\1\165\1\162\1\160\1\163\1\165\1\155\1\156\1\170\1\141\1\163\1\171\1\154\5\uffff\1\163\1\145\1\144\1\172\1\145\1\154\1\147\1\162\1\154\1\157\1\164\1\162\1\166\1\162\1\164\1\172\1\164\1\145\1\172\1\145\4\172\1\164\1\72\1\163\1\164\1\120\1\102\1\uffff\1\154\1\157\2\145\1\151\1\165\1\145\1\141\1\151\1\145\1\141\1\151\1\145\1\uffff\2\172\1\uffff\1\172\4\uffff\1\172\1\uffff\2\145\1\157\1\141\1\172\1\171\1\172\1\163\1\143\1\162\1\146\1\147\1\143\1\164\1\151\1\147\1\162\4\uffff\1\172\2\162\1\154\1\uffff\1\155\1\uffff\1\163\1\141\1\143\1\165\2\145\1\122\1\156\1\116\1\143\1\111\1\164\1\141\1\145\1\172\1\163\1\145\1\154\2\172\1\145\1\141\1\145\2\141\1\145\1\120\1\172\2\156\1\uffff\1\172\1\163\1\172\2\uffff\1\146\1\155\1\162\1\160\1\155\1\156\1\172\1\uffff\1\143\1\164\1\uffff\1\172\1\uffff\1\172\1\145\1\172\1\122\1\145\1\164\1\uffff\1\145\1\172\2\uffff\1\72\1\uffff\1\145\1\72\1\172\1\162\2\uffff\1\146\2\uffff\2\172\2\uffff";
    static final String DFA12_acceptS =
        "\5\uffff\1\5\1\6\1\uffff\1\10\13\uffff\1\42\1\43\3\uffff\1\47\1\50\1\uffff\1\42\3\uffff\1\5\1\6\1\uffff\1\10\23\uffff\1\43\1\44\1\45\1\46\1\47\36\uffff\1\4\15\uffff\1\23\2\uffff\1\33\1\uffff\1\24\1\26\1\27\1\25\1\uffff\1\36\21\uffff\1\17\1\21\1\41\1\32\4\uffff\1\7\1\uffff\1\12\36\uffff\1\31\3\uffff\1\15\1\20\7\uffff\1\2\2\uffff\1\13\1\uffff\1\14\6\uffff\1\1\2\uffff\1\22\1\34\1\uffff\1\16\4\uffff\1\11\1\35\1\uffff\1\40\1\30\2\uffff\1\3\1\37";
    static final String DFA12_specialS =
        "\1\2\25\uffff\1\0\1\1\u00c2\uffff}>";
    static final String[] DFA12_transitionS = {
            "\11\32\2\31\2\32\1\31\22\32\1\31\1\32\1\26\4\32\1\27\7\32\1\30\12\25\3\32\1\10\3\32\2\24\1\1\10\24\1\3\1\24\1\2\14\24\4\32\1\24\1\32\1\4\1\24\1\15\1\11\1\24\1\23\1\24\1\21\1\12\1\24\1\22\1\7\1\20\2\24\1\16\1\24\1\13\1\14\1\17\6\24\1\5\1\32\1\6\uff82\32",
            "\1\33",
            "\1\35",
            "\1\36",
            "\1\37",
            "",
            "",
            "\1\42",
            "",
            "\1\44",
            "\1\45\1\46",
            "\1\47",
            "\1\51\16\uffff\1\50",
            "\1\52\1\53",
            "\1\54",
            "\1\56\5\uffff\1\57\6\uffff\1\55",
            "\1\62\3\uffff\1\60\3\uffff\1\61",
            "\1\64\1\63",
            "\1\65",
            "\1\66",
            "",
            "",
            "\0\70",
            "\0\70",
            "\1\71\4\uffff\1\72",
            "",
            "",
            "\1\74",
            "",
            "\1\75",
            "\1\76",
            "\1\77",
            "",
            "",
            "\1\100",
            "",
            "\1\101",
            "\1\102",
            "\1\103",
            "\1\104\2\uffff\1\105",
            "\1\106\15\uffff\1\107",
            "\1\111\16\uffff\1\110",
            "\1\112",
            "\1\113",
            "\1\114",
            "\1\115",
            "\1\116",
            "\1\117",
            "\1\120",
            "\1\121",
            "\1\122",
            "\1\123",
            "\1\124",
            "\1\125",
            "\1\126",
            "",
            "",
            "",
            "",
            "",
            "\1\127",
            "\1\130",
            "\1\131",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\133",
            "\1\134",
            "\1\135",
            "\1\136",
            "\1\137",
            "\1\140",
            "\1\141",
            "\1\142",
            "\1\143",
            "\1\144",
            "\1\146\15\uffff\1\145",
            "\1\34\2\uffff\12\34\7\uffff\17\34\1\147\12\34\4\uffff\1\34\1\uffff\32\34",
            "\1\151",
            "\1\152",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\154",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\161",
            "\1\162",
            "\1\163",
            "\1\164",
            "\1\165",
            "\1\166",
            "",
            "\1\167",
            "\1\170",
            "\1\171",
            "\1\172",
            "\1\173",
            "\1\174",
            "\1\175",
            "\1\176",
            "\1\177",
            "\1\u0080",
            "\1\u0081",
            "\1\u0082",
            "\1\u0083",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "",
            "",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\1\u0088",
            "\1\u0089",
            "\1\u008a",
            "\1\u008b",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u008d",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u008f",
            "\1\u0090",
            "\1\u0091",
            "\1\u0092",
            "\1\u0093",
            "\1\u0094",
            "\1\u0095",
            "\1\u0096",
            "\1\u0097",
            "\1\u0098",
            "",
            "",
            "",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u0099",
            "\1\u009a",
            "\1\u009b",
            "",
            "\1\u009c",
            "",
            "\1\u009d",
            "\1\u009e",
            "\1\u009f",
            "\1\u00a0",
            "\1\u00a1",
            "\1\u00a2",
            "\1\u00a4\3\uffff\1\u00a3",
            "\1\u00a5",
            "\1\u00a6\1\u00a7",
            "\1\u00a8",
            "\1\u00a9",
            "\1\u00aa",
            "\1\u00ab",
            "\1\u00ac",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00ae",
            "\1\u00af",
            "\1\u00b0",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00b3",
            "\1\u00b4",
            "\1\u00b5",
            "\1\u00b6",
            "\1\u00b7",
            "\1\u00b8",
            "\1\u00b9",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00bb",
            "\1\u00bc",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00be",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "",
            "\1\u00c0",
            "\1\u00c1",
            "\1\u00c2",
            "\1\u00c3",
            "\1\u00c4",
            "\1\u00c5",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\1\u00c7",
            "\1\u00c8",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00cb",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00cd",
            "\1\u00ce",
            "\1\u00cf",
            "",
            "\1\u00d0",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "",
            "\1\u00d2",
            "",
            "\1\u00d3",
            "\1\u00d4",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u00d6",
            "",
            "",
            "\1\u00d7",
            "",
            "",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\34\2\uffff\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            ""
    };

    static final short[] DFA12_eot = DFA.unpackEncodedString(DFA12_eotS);
    static final short[] DFA12_eof = DFA.unpackEncodedString(DFA12_eofS);
    static final char[] DFA12_min = DFA.unpackEncodedStringToUnsignedChars(DFA12_minS);
    static final char[] DFA12_max = DFA.unpackEncodedStringToUnsignedChars(DFA12_maxS);
    static final short[] DFA12_accept = DFA.unpackEncodedString(DFA12_acceptS);
    static final short[] DFA12_special = DFA.unpackEncodedString(DFA12_specialS);
    static final short[][] DFA12_transition;

    static {
        int numStates = DFA12_transitionS.length;
        DFA12_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA12_transition[i] = DFA.unpackEncodedString(DFA12_transitionS[i]);
        }
    }

    class DFA12 extends DFA {

        public DFA12(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 12;
            this.eot = DFA12_eot;
            this.eof = DFA12_eof;
            this.min = DFA12_min;
            this.max = DFA12_max;
            this.accept = DFA12_accept;
            this.special = DFA12_special;
            this.transition = DFA12_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( T__12 | T__13 | T__14 | T__15 | T__16 | T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | T__25 | T__26 | T__27 | T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | RULE_BOOLEAN | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_SL_COMMENT | RULE_WS | RULE_ANY_OTHER );";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            IntStream input = _input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA12_22 = input.LA(1);

                        s = -1;
                        if ( ((LA12_22>='\u0000' && LA12_22<='\uFFFF')) ) {s = 56;}

                        else s = 26;

                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA12_23 = input.LA(1);

                        s = -1;
                        if ( ((LA12_23>='\u0000' && LA12_23<='\uFFFF')) ) {s = 56;}

                        else s = 26;

                        if ( s>=0 ) return s;
                        break;
                    case 2 : 
                        int LA12_0 = input.LA(1);

                        s = -1;
                        if ( (LA12_0=='C') ) {s = 1;}

                        else if ( (LA12_0=='N') ) {s = 2;}

                        else if ( (LA12_0=='L') ) {s = 3;}

                        else if ( (LA12_0=='a') ) {s = 4;}

                        else if ( (LA12_0=='{') ) {s = 5;}

                        else if ( (LA12_0=='}') ) {s = 6;}

                        else if ( (LA12_0=='l') ) {s = 7;}

                        else if ( (LA12_0=='=') ) {s = 8;}

                        else if ( (LA12_0=='d') ) {s = 9;}

                        else if ( (LA12_0=='i') ) {s = 10;}

                        else if ( (LA12_0=='r') ) {s = 11;}

                        else if ( (LA12_0=='s') ) {s = 12;}

                        else if ( (LA12_0=='c') ) {s = 13;}

                        else if ( (LA12_0=='p') ) {s = 14;}

                        else if ( (LA12_0=='t') ) {s = 15;}

                        else if ( (LA12_0=='m') ) {s = 16;}

                        else if ( (LA12_0=='h') ) {s = 17;}

                        else if ( (LA12_0=='k') ) {s = 18;}

                        else if ( (LA12_0=='f') ) {s = 19;}

                        else if ( ((LA12_0>='A' && LA12_0<='B')||(LA12_0>='D' && LA12_0<='K')||LA12_0=='M'||(LA12_0>='O' && LA12_0<='Z')||LA12_0=='_'||LA12_0=='b'||LA12_0=='e'||LA12_0=='g'||LA12_0=='j'||(LA12_0>='n' && LA12_0<='o')||LA12_0=='q'||(LA12_0>='u' && LA12_0<='z')) ) {s = 20;}

                        else if ( ((LA12_0>='0' && LA12_0<='9')) ) {s = 21;}

                        else if ( (LA12_0=='\"') ) {s = 22;}

                        else if ( (LA12_0=='\'') ) {s = 23;}

                        else if ( (LA12_0=='/') ) {s = 24;}

                        else if ( ((LA12_0>='\t' && LA12_0<='\n')||LA12_0=='\r'||LA12_0==' ') ) {s = 25;}

                        else if ( ((LA12_0>='\u0000' && LA12_0<='\b')||(LA12_0>='\u000B' && LA12_0<='\f')||(LA12_0>='\u000E' && LA12_0<='\u001F')||LA12_0=='!'||(LA12_0>='#' && LA12_0<='&')||(LA12_0>='(' && LA12_0<='.')||(LA12_0>=':' && LA12_0<='<')||(LA12_0>='>' && LA12_0<='@')||(LA12_0>='[' && LA12_0<='^')||LA12_0=='`'||LA12_0=='|'||(LA12_0>='~' && LA12_0<='\uFFFF')) ) {s = 26;}

                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 12, _s, input);
            error(nvae);
            throw nvae;
        }
    }
 

}