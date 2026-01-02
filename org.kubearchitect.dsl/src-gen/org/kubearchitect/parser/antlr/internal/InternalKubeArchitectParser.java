package org.kubearchitect.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.kubearchitect.services.KubeArchitectGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalKubeArchitectParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_BOOLEAN", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'app'", "'{'", "'}'", "'label'", "'='", "'deployment'", "'image'", "'replicas'", "'stateful'", "'storage'", "'container'", "'port'", "'service'", "'type'", "'resources'", "'cpu'", "'mem'", "'hpa'", "'min'", "'max'", "'cpuPercent'", "'ingress'", "'host'", "'tls'", "'secretRef'", "'secretName:'", "'key:'", "'configMapRef'", "'configName:'", "'ClusterIP'", "'NodePort'", "'LoadBalancer'"
    };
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


        public InternalKubeArchitectParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalKubeArchitectParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalKubeArchitectParser.tokenNames; }
    public String getGrammarFileName() { return "InternalKubeArchitect.g"; }



     	private KubeArchitectGrammarAccess grammarAccess;

        public InternalKubeArchitectParser(TokenStream input, KubeArchitectGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected KubeArchitectGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalKubeArchitect.g:65:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalKubeArchitect.g:65:46: (iv_ruleModel= ruleModel EOF )
            // InternalKubeArchitect.g:66:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalKubeArchitect.g:72:1: ruleModel returns [EObject current=null] : ( (lv_apps_0_0= ruleApp ) )* ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        EObject lv_apps_0_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:78:2: ( ( (lv_apps_0_0= ruleApp ) )* )
            // InternalKubeArchitect.g:79:2: ( (lv_apps_0_0= ruleApp ) )*
            {
            // InternalKubeArchitect.g:79:2: ( (lv_apps_0_0= ruleApp ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==12) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalKubeArchitect.g:80:3: (lv_apps_0_0= ruleApp )
            	    {
            	    // InternalKubeArchitect.g:80:3: (lv_apps_0_0= ruleApp )
            	    // InternalKubeArchitect.g:81:4: lv_apps_0_0= ruleApp
            	    {

            	    				newCompositeNode(grammarAccess.getModelAccess().getAppsAppParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_apps_0_0=ruleApp();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getModelRule());
            	    				}
            	    				add(
            	    					current,
            	    					"apps",
            	    					lv_apps_0_0,
            	    					"org.kubearchitect.KubeArchitect.App");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleApp"
    // InternalKubeArchitect.g:101:1: entryRuleApp returns [EObject current=null] : iv_ruleApp= ruleApp EOF ;
    public final EObject entryRuleApp() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleApp = null;


        try {
            // InternalKubeArchitect.g:101:44: (iv_ruleApp= ruleApp EOF )
            // InternalKubeArchitect.g:102:2: iv_ruleApp= ruleApp EOF
            {
             newCompositeNode(grammarAccess.getAppRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleApp=ruleApp();

            state._fsp--;

             current =iv_ruleApp; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleApp"


    // $ANTLR start "ruleApp"
    // InternalKubeArchitect.g:108:1: ruleApp returns [EObject current=null] : (otherlv_0= 'app' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_namespace_3_0= RULE_STRING ) )? ( (lv_labels_4_0= ruleLabel ) )* ( (lv_components_5_0= ruleComponent ) )+ ( (lv_ingress_6_0= ruleIngress ) )? ( (lv_autoscaler_7_0= ruleAutoscaler ) )? otherlv_8= '}' ) ;
    public final EObject ruleApp() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_namespace_3_0=null;
        Token otherlv_8=null;
        EObject lv_labels_4_0 = null;

        EObject lv_components_5_0 = null;

        EObject lv_ingress_6_0 = null;

        EObject lv_autoscaler_7_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:114:2: ( (otherlv_0= 'app' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_namespace_3_0= RULE_STRING ) )? ( (lv_labels_4_0= ruleLabel ) )* ( (lv_components_5_0= ruleComponent ) )+ ( (lv_ingress_6_0= ruleIngress ) )? ( (lv_autoscaler_7_0= ruleAutoscaler ) )? otherlv_8= '}' ) )
            // InternalKubeArchitect.g:115:2: (otherlv_0= 'app' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_namespace_3_0= RULE_STRING ) )? ( (lv_labels_4_0= ruleLabel ) )* ( (lv_components_5_0= ruleComponent ) )+ ( (lv_ingress_6_0= ruleIngress ) )? ( (lv_autoscaler_7_0= ruleAutoscaler ) )? otherlv_8= '}' )
            {
            // InternalKubeArchitect.g:115:2: (otherlv_0= 'app' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_namespace_3_0= RULE_STRING ) )? ( (lv_labels_4_0= ruleLabel ) )* ( (lv_components_5_0= ruleComponent ) )+ ( (lv_ingress_6_0= ruleIngress ) )? ( (lv_autoscaler_7_0= ruleAutoscaler ) )? otherlv_8= '}' )
            // InternalKubeArchitect.g:116:3: otherlv_0= 'app' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_namespace_3_0= RULE_STRING ) )? ( (lv_labels_4_0= ruleLabel ) )* ( (lv_components_5_0= ruleComponent ) )+ ( (lv_ingress_6_0= ruleIngress ) )? ( (lv_autoscaler_7_0= ruleAutoscaler ) )? otherlv_8= '}'
            {
            otherlv_0=(Token)match(input,12,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getAppAccess().getAppKeyword_0());
            		
            // InternalKubeArchitect.g:120:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:121:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:121:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:122:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getAppAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAppRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getAppAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalKubeArchitect.g:142:3: ( (lv_namespace_3_0= RULE_STRING ) )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==RULE_STRING) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalKubeArchitect.g:143:4: (lv_namespace_3_0= RULE_STRING )
                    {
                    // InternalKubeArchitect.g:143:4: (lv_namespace_3_0= RULE_STRING )
                    // InternalKubeArchitect.g:144:5: lv_namespace_3_0= RULE_STRING
                    {
                    lv_namespace_3_0=(Token)match(input,RULE_STRING,FOLLOW_6); 

                    					newLeafNode(lv_namespace_3_0, grammarAccess.getAppAccess().getNamespaceSTRINGTerminalRuleCall_3_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAppRule());
                    					}
                    					setWithLastConsumed(
                    						current,
                    						"namespace",
                    						lv_namespace_3_0,
                    						"org.eclipse.xtext.common.Terminals.STRING");
                    				

                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:160:3: ( (lv_labels_4_0= ruleLabel ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==15) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalKubeArchitect.g:161:4: (lv_labels_4_0= ruleLabel )
            	    {
            	    // InternalKubeArchitect.g:161:4: (lv_labels_4_0= ruleLabel )
            	    // InternalKubeArchitect.g:162:5: lv_labels_4_0= ruleLabel
            	    {

            	    					newCompositeNode(grammarAccess.getAppAccess().getLabelsLabelParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_labels_4_0=ruleLabel();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getAppRule());
            	    					}
            	    					add(
            	    						current,
            	    						"labels",
            	    						lv_labels_4_0,
            	    						"org.kubearchitect.KubeArchitect.Label");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            // InternalKubeArchitect.g:179:3: ( (lv_components_5_0= ruleComponent ) )+
            int cnt4=0;
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==17||LA4_0==20) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalKubeArchitect.g:180:4: (lv_components_5_0= ruleComponent )
            	    {
            	    // InternalKubeArchitect.g:180:4: (lv_components_5_0= ruleComponent )
            	    // InternalKubeArchitect.g:181:5: lv_components_5_0= ruleComponent
            	    {

            	    					newCompositeNode(grammarAccess.getAppAccess().getComponentsComponentParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_7);
            	    lv_components_5_0=ruleComponent();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getAppRule());
            	    					}
            	    					add(
            	    						current,
            	    						"components",
            	    						lv_components_5_0,
            	    						"org.kubearchitect.KubeArchitect.Component");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt4 >= 1 ) break loop4;
                        EarlyExitException eee =
                            new EarlyExitException(4, input);
                        throw eee;
                }
                cnt4++;
            } while (true);

            // InternalKubeArchitect.g:198:3: ( (lv_ingress_6_0= ruleIngress ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==33) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalKubeArchitect.g:199:4: (lv_ingress_6_0= ruleIngress )
                    {
                    // InternalKubeArchitect.g:199:4: (lv_ingress_6_0= ruleIngress )
                    // InternalKubeArchitect.g:200:5: lv_ingress_6_0= ruleIngress
                    {

                    					newCompositeNode(grammarAccess.getAppAccess().getIngressIngressParserRuleCall_6_0());
                    				
                    pushFollow(FOLLOW_8);
                    lv_ingress_6_0=ruleIngress();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getAppRule());
                    					}
                    					set(
                    						current,
                    						"ingress",
                    						lv_ingress_6_0,
                    						"org.kubearchitect.KubeArchitect.Ingress");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:217:3: ( (lv_autoscaler_7_0= ruleAutoscaler ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==29) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalKubeArchitect.g:218:4: (lv_autoscaler_7_0= ruleAutoscaler )
                    {
                    // InternalKubeArchitect.g:218:4: (lv_autoscaler_7_0= ruleAutoscaler )
                    // InternalKubeArchitect.g:219:5: lv_autoscaler_7_0= ruleAutoscaler
                    {

                    					newCompositeNode(grammarAccess.getAppAccess().getAutoscalerAutoscalerParserRuleCall_7_0());
                    				
                    pushFollow(FOLLOW_9);
                    lv_autoscaler_7_0=ruleAutoscaler();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getAppRule());
                    					}
                    					set(
                    						current,
                    						"autoscaler",
                    						lv_autoscaler_7_0,
                    						"org.kubearchitect.KubeArchitect.Autoscaler");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getAppAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleApp"


    // $ANTLR start "entryRuleLabel"
    // InternalKubeArchitect.g:244:1: entryRuleLabel returns [EObject current=null] : iv_ruleLabel= ruleLabel EOF ;
    public final EObject entryRuleLabel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLabel = null;


        try {
            // InternalKubeArchitect.g:244:46: (iv_ruleLabel= ruleLabel EOF )
            // InternalKubeArchitect.g:245:2: iv_ruleLabel= ruleLabel EOF
            {
             newCompositeNode(grammarAccess.getLabelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLabel=ruleLabel();

            state._fsp--;

             current =iv_ruleLabel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLabel"


    // $ANTLR start "ruleLabel"
    // InternalKubeArchitect.g:251:1: ruleLabel returns [EObject current=null] : (otherlv_0= 'label' ( (lv_key_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_value_3_0= RULE_STRING ) ) ) ;
    public final EObject ruleLabel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_key_1_0=null;
        Token otherlv_2=null;
        Token lv_value_3_0=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:257:2: ( (otherlv_0= 'label' ( (lv_key_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_value_3_0= RULE_STRING ) ) ) )
            // InternalKubeArchitect.g:258:2: (otherlv_0= 'label' ( (lv_key_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_value_3_0= RULE_STRING ) ) )
            {
            // InternalKubeArchitect.g:258:2: (otherlv_0= 'label' ( (lv_key_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_value_3_0= RULE_STRING ) ) )
            // InternalKubeArchitect.g:259:3: otherlv_0= 'label' ( (lv_key_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_value_3_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,15,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getLabelAccess().getLabelKeyword_0());
            		
            // InternalKubeArchitect.g:263:3: ( (lv_key_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:264:4: (lv_key_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:264:4: (lv_key_1_0= RULE_ID )
            // InternalKubeArchitect.g:265:5: lv_key_1_0= RULE_ID
            {
            lv_key_1_0=(Token)match(input,RULE_ID,FOLLOW_10); 

            					newLeafNode(lv_key_1_0, grammarAccess.getLabelAccess().getKeyIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLabelRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,16,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getLabelAccess().getEqualsSignKeyword_2());
            		
            // InternalKubeArchitect.g:285:3: ( (lv_value_3_0= RULE_STRING ) )
            // InternalKubeArchitect.g:286:4: (lv_value_3_0= RULE_STRING )
            {
            // InternalKubeArchitect.g:286:4: (lv_value_3_0= RULE_STRING )
            // InternalKubeArchitect.g:287:5: lv_value_3_0= RULE_STRING
            {
            lv_value_3_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_value_3_0, grammarAccess.getLabelAccess().getValueSTRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLabelRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_3_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLabel"


    // $ANTLR start "entryRuleComponent"
    // InternalKubeArchitect.g:307:1: entryRuleComponent returns [EObject current=null] : iv_ruleComponent= ruleComponent EOF ;
    public final EObject entryRuleComponent() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComponent = null;


        try {
            // InternalKubeArchitect.g:307:50: (iv_ruleComponent= ruleComponent EOF )
            // InternalKubeArchitect.g:308:2: iv_ruleComponent= ruleComponent EOF
            {
             newCompositeNode(grammarAccess.getComponentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComponent=ruleComponent();

            state._fsp--;

             current =iv_ruleComponent; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComponent"


    // $ANTLR start "ruleComponent"
    // InternalKubeArchitect.g:314:1: ruleComponent returns [EObject current=null] : (this_Deployment_0= ruleDeployment | this_Stateful_1= ruleStateful ) ;
    public final EObject ruleComponent() throws RecognitionException {
        EObject current = null;

        EObject this_Deployment_0 = null;

        EObject this_Stateful_1 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:320:2: ( (this_Deployment_0= ruleDeployment | this_Stateful_1= ruleStateful ) )
            // InternalKubeArchitect.g:321:2: (this_Deployment_0= ruleDeployment | this_Stateful_1= ruleStateful )
            {
            // InternalKubeArchitect.g:321:2: (this_Deployment_0= ruleDeployment | this_Stateful_1= ruleStateful )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==17) ) {
                alt7=1;
            }
            else if ( (LA7_0==20) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalKubeArchitect.g:322:3: this_Deployment_0= ruleDeployment
                    {

                    			newCompositeNode(grammarAccess.getComponentAccess().getDeploymentParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Deployment_0=ruleDeployment();

                    state._fsp--;


                    			current = this_Deployment_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:331:3: this_Stateful_1= ruleStateful
                    {

                    			newCompositeNode(grammarAccess.getComponentAccess().getStatefulParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Stateful_1=ruleStateful();

                    state._fsp--;


                    			current = this_Stateful_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComponent"


    // $ANTLR start "entryRuleDeployment"
    // InternalKubeArchitect.g:343:1: entryRuleDeployment returns [EObject current=null] : iv_ruleDeployment= ruleDeployment EOF ;
    public final EObject entryRuleDeployment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDeployment = null;


        try {
            // InternalKubeArchitect.g:343:51: (iv_ruleDeployment= ruleDeployment EOF )
            // InternalKubeArchitect.g:344:2: iv_ruleDeployment= ruleDeployment EOF
            {
             newCompositeNode(grammarAccess.getDeploymentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDeployment=ruleDeployment();

            state._fsp--;

             current =iv_ruleDeployment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDeployment"


    // $ANTLR start "ruleDeployment"
    // InternalKubeArchitect.g:350:1: ruleDeployment returns [EObject current=null] : (otherlv_0= 'deployment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )? (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )? ( (lv_containers_7_0= ruleContainer ) )+ ( (lv_service_8_0= ruleService ) )? ( (lv_secretRefs_9_0= ruleSecretRef ) )* ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )* otherlv_11= '}' ) ;
    public final EObject ruleDeployment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_image_4_0=null;
        Token otherlv_5=null;
        Token lv_replicas_6_0=null;
        Token otherlv_11=null;
        EObject lv_containers_7_0 = null;

        EObject lv_service_8_0 = null;

        EObject lv_secretRefs_9_0 = null;

        EObject lv_configMapRefs_10_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:356:2: ( (otherlv_0= 'deployment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )? (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )? ( (lv_containers_7_0= ruleContainer ) )+ ( (lv_service_8_0= ruleService ) )? ( (lv_secretRefs_9_0= ruleSecretRef ) )* ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )* otherlv_11= '}' ) )
            // InternalKubeArchitect.g:357:2: (otherlv_0= 'deployment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )? (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )? ( (lv_containers_7_0= ruleContainer ) )+ ( (lv_service_8_0= ruleService ) )? ( (lv_secretRefs_9_0= ruleSecretRef ) )* ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )* otherlv_11= '}' )
            {
            // InternalKubeArchitect.g:357:2: (otherlv_0= 'deployment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )? (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )? ( (lv_containers_7_0= ruleContainer ) )+ ( (lv_service_8_0= ruleService ) )? ( (lv_secretRefs_9_0= ruleSecretRef ) )* ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )* otherlv_11= '}' )
            // InternalKubeArchitect.g:358:3: otherlv_0= 'deployment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )? (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )? ( (lv_containers_7_0= ruleContainer ) )+ ( (lv_service_8_0= ruleService ) )? ( (lv_secretRefs_9_0= ruleSecretRef ) )* ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )* otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getDeploymentAccess().getDeploymentKeyword_0());
            		
            // InternalKubeArchitect.g:362:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:363:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:363:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:364:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getDeploymentAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDeploymentRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getDeploymentAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalKubeArchitect.g:384:3: (otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==18) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalKubeArchitect.g:385:4: otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,18,FOLLOW_11); 

                    				newLeafNode(otherlv_3, grammarAccess.getDeploymentAccess().getImageKeyword_3_0());
                    			
                    // InternalKubeArchitect.g:389:4: ( (lv_image_4_0= RULE_STRING ) )
                    // InternalKubeArchitect.g:390:5: (lv_image_4_0= RULE_STRING )
                    {
                    // InternalKubeArchitect.g:390:5: (lv_image_4_0= RULE_STRING )
                    // InternalKubeArchitect.g:391:6: lv_image_4_0= RULE_STRING
                    {
                    lv_image_4_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

                    						newLeafNode(lv_image_4_0, grammarAccess.getDeploymentAccess().getImageSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDeploymentRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"image",
                    							lv_image_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:408:3: (otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==19) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalKubeArchitect.g:409:4: otherlv_5= 'replicas' ( (lv_replicas_6_0= RULE_INT ) )
                    {
                    otherlv_5=(Token)match(input,19,FOLLOW_13); 

                    				newLeafNode(otherlv_5, grammarAccess.getDeploymentAccess().getReplicasKeyword_4_0());
                    			
                    // InternalKubeArchitect.g:413:4: ( (lv_replicas_6_0= RULE_INT ) )
                    // InternalKubeArchitect.g:414:5: (lv_replicas_6_0= RULE_INT )
                    {
                    // InternalKubeArchitect.g:414:5: (lv_replicas_6_0= RULE_INT )
                    // InternalKubeArchitect.g:415:6: lv_replicas_6_0= RULE_INT
                    {
                    lv_replicas_6_0=(Token)match(input,RULE_INT,FOLLOW_12); 

                    						newLeafNode(lv_replicas_6_0, grammarAccess.getDeploymentAccess().getReplicasINTTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDeploymentRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"replicas",
                    							lv_replicas_6_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:432:3: ( (lv_containers_7_0= ruleContainer ) )+
            int cnt10=0;
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( (LA10_0==22) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalKubeArchitect.g:433:4: (lv_containers_7_0= ruleContainer )
            	    {
            	    // InternalKubeArchitect.g:433:4: (lv_containers_7_0= ruleContainer )
            	    // InternalKubeArchitect.g:434:5: lv_containers_7_0= ruleContainer
            	    {

            	    					newCompositeNode(grammarAccess.getDeploymentAccess().getContainersContainerParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_14);
            	    lv_containers_7_0=ruleContainer();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDeploymentRule());
            	    					}
            	    					add(
            	    						current,
            	    						"containers",
            	    						lv_containers_7_0,
            	    						"org.kubearchitect.KubeArchitect.Container");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt10 >= 1 ) break loop10;
                        EarlyExitException eee =
                            new EarlyExitException(10, input);
                        throw eee;
                }
                cnt10++;
            } while (true);

            // InternalKubeArchitect.g:451:3: ( (lv_service_8_0= ruleService ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==24) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalKubeArchitect.g:452:4: (lv_service_8_0= ruleService )
                    {
                    // InternalKubeArchitect.g:452:4: (lv_service_8_0= ruleService )
                    // InternalKubeArchitect.g:453:5: lv_service_8_0= ruleService
                    {

                    					newCompositeNode(grammarAccess.getDeploymentAccess().getServiceServiceParserRuleCall_6_0());
                    				
                    pushFollow(FOLLOW_15);
                    lv_service_8_0=ruleService();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDeploymentRule());
                    					}
                    					set(
                    						current,
                    						"service",
                    						lv_service_8_0,
                    						"org.kubearchitect.KubeArchitect.Service");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:470:3: ( (lv_secretRefs_9_0= ruleSecretRef ) )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==36) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // InternalKubeArchitect.g:471:4: (lv_secretRefs_9_0= ruleSecretRef )
            	    {
            	    // InternalKubeArchitect.g:471:4: (lv_secretRefs_9_0= ruleSecretRef )
            	    // InternalKubeArchitect.g:472:5: lv_secretRefs_9_0= ruleSecretRef
            	    {

            	    					newCompositeNode(grammarAccess.getDeploymentAccess().getSecretRefsSecretRefParserRuleCall_7_0());
            	    				
            	    pushFollow(FOLLOW_15);
            	    lv_secretRefs_9_0=ruleSecretRef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDeploymentRule());
            	    					}
            	    					add(
            	    						current,
            	    						"secretRefs",
            	    						lv_secretRefs_9_0,
            	    						"org.kubearchitect.KubeArchitect.SecretRef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);

            // InternalKubeArchitect.g:489:3: ( (lv_configMapRefs_10_0= ruleConfigMapRef ) )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==39) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalKubeArchitect.g:490:4: (lv_configMapRefs_10_0= ruleConfigMapRef )
            	    {
            	    // InternalKubeArchitect.g:490:4: (lv_configMapRefs_10_0= ruleConfigMapRef )
            	    // InternalKubeArchitect.g:491:5: lv_configMapRefs_10_0= ruleConfigMapRef
            	    {

            	    					newCompositeNode(grammarAccess.getDeploymentAccess().getConfigMapRefsConfigMapRefParserRuleCall_8_0());
            	    				
            	    pushFollow(FOLLOW_16);
            	    lv_configMapRefs_10_0=ruleConfigMapRef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDeploymentRule());
            	    					}
            	    					add(
            	    						current,
            	    						"configMapRefs",
            	    						lv_configMapRefs_10_0,
            	    						"org.kubearchitect.KubeArchitect.ConfigMapRef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

            otherlv_11=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getDeploymentAccess().getRightCurlyBracketKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDeployment"


    // $ANTLR start "entryRuleStateful"
    // InternalKubeArchitect.g:516:1: entryRuleStateful returns [EObject current=null] : iv_ruleStateful= ruleStateful EOF ;
    public final EObject entryRuleStateful() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStateful = null;


        try {
            // InternalKubeArchitect.g:516:49: (iv_ruleStateful= ruleStateful EOF )
            // InternalKubeArchitect.g:517:2: iv_ruleStateful= ruleStateful EOF
            {
             newCompositeNode(grammarAccess.getStatefulRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStateful=ruleStateful();

            state._fsp--;

             current =iv_ruleStateful; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStateful"


    // $ANTLR start "ruleStateful"
    // InternalKubeArchitect.g:523:1: ruleStateful returns [EObject current=null] : (otherlv_0= 'stateful' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) otherlv_5= 'storage' ( (lv_storage_6_0= RULE_STRING ) ) ( (lv_service_7_0= ruleService ) )? otherlv_8= '}' ) ;
    public final EObject ruleStateful() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_image_4_0=null;
        Token otherlv_5=null;
        Token lv_storage_6_0=null;
        Token otherlv_8=null;
        EObject lv_service_7_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:529:2: ( (otherlv_0= 'stateful' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) otherlv_5= 'storage' ( (lv_storage_6_0= RULE_STRING ) ) ( (lv_service_7_0= ruleService ) )? otherlv_8= '}' ) )
            // InternalKubeArchitect.g:530:2: (otherlv_0= 'stateful' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) otherlv_5= 'storage' ( (lv_storage_6_0= RULE_STRING ) ) ( (lv_service_7_0= ruleService ) )? otherlv_8= '}' )
            {
            // InternalKubeArchitect.g:530:2: (otherlv_0= 'stateful' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) otherlv_5= 'storage' ( (lv_storage_6_0= RULE_STRING ) ) ( (lv_service_7_0= ruleService ) )? otherlv_8= '}' )
            // InternalKubeArchitect.g:531:3: otherlv_0= 'stateful' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'image' ( (lv_image_4_0= RULE_STRING ) ) otherlv_5= 'storage' ( (lv_storage_6_0= RULE_STRING ) ) ( (lv_service_7_0= ruleService ) )? otherlv_8= '}'
            {
            otherlv_0=(Token)match(input,20,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getStatefulAccess().getStatefulKeyword_0());
            		
            // InternalKubeArchitect.g:535:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:536:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:536:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:537:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getStatefulAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStatefulRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_17); 

            			newLeafNode(otherlv_2, grammarAccess.getStatefulAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,18,FOLLOW_11); 

            			newLeafNode(otherlv_3, grammarAccess.getStatefulAccess().getImageKeyword_3());
            		
            // InternalKubeArchitect.g:561:3: ( (lv_image_4_0= RULE_STRING ) )
            // InternalKubeArchitect.g:562:4: (lv_image_4_0= RULE_STRING )
            {
            // InternalKubeArchitect.g:562:4: (lv_image_4_0= RULE_STRING )
            // InternalKubeArchitect.g:563:5: lv_image_4_0= RULE_STRING
            {
            lv_image_4_0=(Token)match(input,RULE_STRING,FOLLOW_18); 

            					newLeafNode(lv_image_4_0, grammarAccess.getStatefulAccess().getImageSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStatefulRule());
            					}
            					setWithLastConsumed(
            						current,
            						"image",
            						lv_image_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_5=(Token)match(input,21,FOLLOW_11); 

            			newLeafNode(otherlv_5, grammarAccess.getStatefulAccess().getStorageKeyword_5());
            		
            // InternalKubeArchitect.g:583:3: ( (lv_storage_6_0= RULE_STRING ) )
            // InternalKubeArchitect.g:584:4: (lv_storage_6_0= RULE_STRING )
            {
            // InternalKubeArchitect.g:584:4: (lv_storage_6_0= RULE_STRING )
            // InternalKubeArchitect.g:585:5: lv_storage_6_0= RULE_STRING
            {
            lv_storage_6_0=(Token)match(input,RULE_STRING,FOLLOW_19); 

            					newLeafNode(lv_storage_6_0, grammarAccess.getStatefulAccess().getStorageSTRINGTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStatefulRule());
            					}
            					setWithLastConsumed(
            						current,
            						"storage",
            						lv_storage_6_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalKubeArchitect.g:601:3: ( (lv_service_7_0= ruleService ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==24) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalKubeArchitect.g:602:4: (lv_service_7_0= ruleService )
                    {
                    // InternalKubeArchitect.g:602:4: (lv_service_7_0= ruleService )
                    // InternalKubeArchitect.g:603:5: lv_service_7_0= ruleService
                    {

                    					newCompositeNode(grammarAccess.getStatefulAccess().getServiceServiceParserRuleCall_7_0());
                    				
                    pushFollow(FOLLOW_9);
                    lv_service_7_0=ruleService();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getStatefulRule());
                    					}
                    					set(
                    						current,
                    						"service",
                    						lv_service_7_0,
                    						"org.kubearchitect.KubeArchitect.Service");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getStatefulAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateful"


    // $ANTLR start "entryRuleContainer"
    // InternalKubeArchitect.g:628:1: entryRuleContainer returns [EObject current=null] : iv_ruleContainer= ruleContainer EOF ;
    public final EObject entryRuleContainer() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleContainer = null;


        try {
            // InternalKubeArchitect.g:628:50: (iv_ruleContainer= ruleContainer EOF )
            // InternalKubeArchitect.g:629:2: iv_ruleContainer= ruleContainer EOF
            {
             newCompositeNode(grammarAccess.getContainerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleContainer=ruleContainer();

            state._fsp--;

             current =iv_ruleContainer; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleContainer"


    // $ANTLR start "ruleContainer"
    // InternalKubeArchitect.g:635:1: ruleContainer returns [EObject current=null] : (otherlv_0= 'container' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'image' ( (lv_image_3_0= RULE_STRING ) ) (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )? ( (lv_resources_6_0= ruleResources ) )? ) ;
    public final EObject ruleContainer() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_image_3_0=null;
        Token otherlv_4=null;
        Token lv_port_5_0=null;
        EObject lv_resources_6_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:641:2: ( (otherlv_0= 'container' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'image' ( (lv_image_3_0= RULE_STRING ) ) (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )? ( (lv_resources_6_0= ruleResources ) )? ) )
            // InternalKubeArchitect.g:642:2: (otherlv_0= 'container' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'image' ( (lv_image_3_0= RULE_STRING ) ) (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )? ( (lv_resources_6_0= ruleResources ) )? )
            {
            // InternalKubeArchitect.g:642:2: (otherlv_0= 'container' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'image' ( (lv_image_3_0= RULE_STRING ) ) (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )? ( (lv_resources_6_0= ruleResources ) )? )
            // InternalKubeArchitect.g:643:3: otherlv_0= 'container' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'image' ( (lv_image_3_0= RULE_STRING ) ) (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )? ( (lv_resources_6_0= ruleResources ) )?
            {
            otherlv_0=(Token)match(input,22,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getContainerAccess().getContainerKeyword_0());
            		
            // InternalKubeArchitect.g:647:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:648:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:648:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:649:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_17); 

            					newLeafNode(lv_name_1_0, grammarAccess.getContainerAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getContainerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,18,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getContainerAccess().getImageKeyword_2());
            		
            // InternalKubeArchitect.g:669:3: ( (lv_image_3_0= RULE_STRING ) )
            // InternalKubeArchitect.g:670:4: (lv_image_3_0= RULE_STRING )
            {
            // InternalKubeArchitect.g:670:4: (lv_image_3_0= RULE_STRING )
            // InternalKubeArchitect.g:671:5: lv_image_3_0= RULE_STRING
            {
            lv_image_3_0=(Token)match(input,RULE_STRING,FOLLOW_20); 

            					newLeafNode(lv_image_3_0, grammarAccess.getContainerAccess().getImageSTRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getContainerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"image",
            						lv_image_3_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalKubeArchitect.g:687:3: (otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==23) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalKubeArchitect.g:688:4: otherlv_4= 'port' ( (lv_port_5_0= RULE_INT ) )
                    {
                    otherlv_4=(Token)match(input,23,FOLLOW_13); 

                    				newLeafNode(otherlv_4, grammarAccess.getContainerAccess().getPortKeyword_4_0());
                    			
                    // InternalKubeArchitect.g:692:4: ( (lv_port_5_0= RULE_INT ) )
                    // InternalKubeArchitect.g:693:5: (lv_port_5_0= RULE_INT )
                    {
                    // InternalKubeArchitect.g:693:5: (lv_port_5_0= RULE_INT )
                    // InternalKubeArchitect.g:694:6: lv_port_5_0= RULE_INT
                    {
                    lv_port_5_0=(Token)match(input,RULE_INT,FOLLOW_21); 

                    						newLeafNode(lv_port_5_0, grammarAccess.getContainerAccess().getPortINTTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getContainerRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"port",
                    							lv_port_5_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:711:3: ( (lv_resources_6_0= ruleResources ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==26) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalKubeArchitect.g:712:4: (lv_resources_6_0= ruleResources )
                    {
                    // InternalKubeArchitect.g:712:4: (lv_resources_6_0= ruleResources )
                    // InternalKubeArchitect.g:713:5: lv_resources_6_0= ruleResources
                    {

                    					newCompositeNode(grammarAccess.getContainerAccess().getResourcesResourcesParserRuleCall_5_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_resources_6_0=ruleResources();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getContainerRule());
                    					}
                    					set(
                    						current,
                    						"resources",
                    						lv_resources_6_0,
                    						"org.kubearchitect.KubeArchitect.Resources");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleContainer"


    // $ANTLR start "entryRuleService"
    // InternalKubeArchitect.g:734:1: entryRuleService returns [EObject current=null] : iv_ruleService= ruleService EOF ;
    public final EObject entryRuleService() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleService = null;


        try {
            // InternalKubeArchitect.g:734:48: (iv_ruleService= ruleService EOF )
            // InternalKubeArchitect.g:735:2: iv_ruleService= ruleService EOF
            {
             newCompositeNode(grammarAccess.getServiceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleService=ruleService();

            state._fsp--;

             current =iv_ruleService; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleService"


    // $ANTLR start "ruleService"
    // InternalKubeArchitect.g:741:1: ruleService returns [EObject current=null] : (otherlv_0= 'service' otherlv_1= 'type' ( (lv_type_2_0= ruleServiceType ) ) (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )? ) ;
    public final EObject ruleService() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token lv_port_4_0=null;
        Enumerator lv_type_2_0 = null;



        	enterRule();

        try {
            // InternalKubeArchitect.g:747:2: ( (otherlv_0= 'service' otherlv_1= 'type' ( (lv_type_2_0= ruleServiceType ) ) (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )? ) )
            // InternalKubeArchitect.g:748:2: (otherlv_0= 'service' otherlv_1= 'type' ( (lv_type_2_0= ruleServiceType ) ) (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )? )
            {
            // InternalKubeArchitect.g:748:2: (otherlv_0= 'service' otherlv_1= 'type' ( (lv_type_2_0= ruleServiceType ) ) (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )? )
            // InternalKubeArchitect.g:749:3: otherlv_0= 'service' otherlv_1= 'type' ( (lv_type_2_0= ruleServiceType ) ) (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )?
            {
            otherlv_0=(Token)match(input,24,FOLLOW_22); 

            			newLeafNode(otherlv_0, grammarAccess.getServiceAccess().getServiceKeyword_0());
            		
            otherlv_1=(Token)match(input,25,FOLLOW_23); 

            			newLeafNode(otherlv_1, grammarAccess.getServiceAccess().getTypeKeyword_1());
            		
            // InternalKubeArchitect.g:757:3: ( (lv_type_2_0= ruleServiceType ) )
            // InternalKubeArchitect.g:758:4: (lv_type_2_0= ruleServiceType )
            {
            // InternalKubeArchitect.g:758:4: (lv_type_2_0= ruleServiceType )
            // InternalKubeArchitect.g:759:5: lv_type_2_0= ruleServiceType
            {

            					newCompositeNode(grammarAccess.getServiceAccess().getTypeServiceTypeEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_24);
            lv_type_2_0=ruleServiceType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getServiceRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_2_0,
            						"org.kubearchitect.KubeArchitect.ServiceType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalKubeArchitect.g:776:3: (otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==23) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalKubeArchitect.g:777:4: otherlv_3= 'port' ( (lv_port_4_0= RULE_INT ) )
                    {
                    otherlv_3=(Token)match(input,23,FOLLOW_13); 

                    				newLeafNode(otherlv_3, grammarAccess.getServiceAccess().getPortKeyword_3_0());
                    			
                    // InternalKubeArchitect.g:781:4: ( (lv_port_4_0= RULE_INT ) )
                    // InternalKubeArchitect.g:782:5: (lv_port_4_0= RULE_INT )
                    {
                    // InternalKubeArchitect.g:782:5: (lv_port_4_0= RULE_INT )
                    // InternalKubeArchitect.g:783:6: lv_port_4_0= RULE_INT
                    {
                    lv_port_4_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    						newLeafNode(lv_port_4_0, grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getServiceRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"port",
                    							lv_port_4_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleService"


    // $ANTLR start "entryRuleResources"
    // InternalKubeArchitect.g:804:1: entryRuleResources returns [EObject current=null] : iv_ruleResources= ruleResources EOF ;
    public final EObject entryRuleResources() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleResources = null;


        try {
            // InternalKubeArchitect.g:804:50: (iv_ruleResources= ruleResources EOF )
            // InternalKubeArchitect.g:805:2: iv_ruleResources= ruleResources EOF
            {
             newCompositeNode(grammarAccess.getResourcesRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleResources=ruleResources();

            state._fsp--;

             current =iv_ruleResources; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleResources"


    // $ANTLR start "ruleResources"
    // InternalKubeArchitect.g:811:1: ruleResources returns [EObject current=null] : (otherlv_0= 'resources' otherlv_1= '{' (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )? (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )? otherlv_6= '}' ) ;
    public final EObject ruleResources() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_cpu_3_0=null;
        Token otherlv_4=null;
        Token lv_mem_5_0=null;
        Token otherlv_6=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:817:2: ( (otherlv_0= 'resources' otherlv_1= '{' (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )? (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )? otherlv_6= '}' ) )
            // InternalKubeArchitect.g:818:2: (otherlv_0= 'resources' otherlv_1= '{' (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )? (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )? otherlv_6= '}' )
            {
            // InternalKubeArchitect.g:818:2: (otherlv_0= 'resources' otherlv_1= '{' (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )? (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )? otherlv_6= '}' )
            // InternalKubeArchitect.g:819:3: otherlv_0= 'resources' otherlv_1= '{' (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )? (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )? otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getResourcesAccess().getResourcesKeyword_0());
            		
            otherlv_1=(Token)match(input,13,FOLLOW_25); 

            			newLeafNode(otherlv_1, grammarAccess.getResourcesAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalKubeArchitect.g:827:3: (otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==27) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalKubeArchitect.g:828:4: otherlv_2= 'cpu' ( (lv_cpu_3_0= RULE_STRING ) )
                    {
                    otherlv_2=(Token)match(input,27,FOLLOW_11); 

                    				newLeafNode(otherlv_2, grammarAccess.getResourcesAccess().getCpuKeyword_2_0());
                    			
                    // InternalKubeArchitect.g:832:4: ( (lv_cpu_3_0= RULE_STRING ) )
                    // InternalKubeArchitect.g:833:5: (lv_cpu_3_0= RULE_STRING )
                    {
                    // InternalKubeArchitect.g:833:5: (lv_cpu_3_0= RULE_STRING )
                    // InternalKubeArchitect.g:834:6: lv_cpu_3_0= RULE_STRING
                    {
                    lv_cpu_3_0=(Token)match(input,RULE_STRING,FOLLOW_26); 

                    						newLeafNode(lv_cpu_3_0, grammarAccess.getResourcesAccess().getCpuSTRINGTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getResourcesRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"cpu",
                    							lv_cpu_3_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalKubeArchitect.g:851:3: (otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==28) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalKubeArchitect.g:852:4: otherlv_4= 'mem' ( (lv_mem_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,28,FOLLOW_11); 

                    				newLeafNode(otherlv_4, grammarAccess.getResourcesAccess().getMemKeyword_3_0());
                    			
                    // InternalKubeArchitect.g:856:4: ( (lv_mem_5_0= RULE_STRING ) )
                    // InternalKubeArchitect.g:857:5: (lv_mem_5_0= RULE_STRING )
                    {
                    // InternalKubeArchitect.g:857:5: (lv_mem_5_0= RULE_STRING )
                    // InternalKubeArchitect.g:858:6: lv_mem_5_0= RULE_STRING
                    {
                    lv_mem_5_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

                    						newLeafNode(lv_mem_5_0, grammarAccess.getResourcesAccess().getMemSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getResourcesRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"mem",
                    							lv_mem_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_6=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getResourcesAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleResources"


    // $ANTLR start "entryRuleAutoscaler"
    // InternalKubeArchitect.g:883:1: entryRuleAutoscaler returns [EObject current=null] : iv_ruleAutoscaler= ruleAutoscaler EOF ;
    public final EObject entryRuleAutoscaler() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAutoscaler = null;


        try {
            // InternalKubeArchitect.g:883:51: (iv_ruleAutoscaler= ruleAutoscaler EOF )
            // InternalKubeArchitect.g:884:2: iv_ruleAutoscaler= ruleAutoscaler EOF
            {
             newCompositeNode(grammarAccess.getAutoscalerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAutoscaler=ruleAutoscaler();

            state._fsp--;

             current =iv_ruleAutoscaler; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAutoscaler"


    // $ANTLR start "ruleAutoscaler"
    // InternalKubeArchitect.g:890:1: ruleAutoscaler returns [EObject current=null] : (otherlv_0= 'hpa' otherlv_1= 'min' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= 'max' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= 'cpuPercent' ( (lv_cpuPercent_6_0= RULE_INT ) ) ) ;
    public final EObject ruleAutoscaler() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_min_2_0=null;
        Token otherlv_3=null;
        Token lv_max_4_0=null;
        Token otherlv_5=null;
        Token lv_cpuPercent_6_0=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:896:2: ( (otherlv_0= 'hpa' otherlv_1= 'min' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= 'max' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= 'cpuPercent' ( (lv_cpuPercent_6_0= RULE_INT ) ) ) )
            // InternalKubeArchitect.g:897:2: (otherlv_0= 'hpa' otherlv_1= 'min' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= 'max' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= 'cpuPercent' ( (lv_cpuPercent_6_0= RULE_INT ) ) )
            {
            // InternalKubeArchitect.g:897:2: (otherlv_0= 'hpa' otherlv_1= 'min' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= 'max' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= 'cpuPercent' ( (lv_cpuPercent_6_0= RULE_INT ) ) )
            // InternalKubeArchitect.g:898:3: otherlv_0= 'hpa' otherlv_1= 'min' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= 'max' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= 'cpuPercent' ( (lv_cpuPercent_6_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_27); 

            			newLeafNode(otherlv_0, grammarAccess.getAutoscalerAccess().getHpaKeyword_0());
            		
            otherlv_1=(Token)match(input,30,FOLLOW_13); 

            			newLeafNode(otherlv_1, grammarAccess.getAutoscalerAccess().getMinKeyword_1());
            		
            // InternalKubeArchitect.g:906:3: ( (lv_min_2_0= RULE_INT ) )
            // InternalKubeArchitect.g:907:4: (lv_min_2_0= RULE_INT )
            {
            // InternalKubeArchitect.g:907:4: (lv_min_2_0= RULE_INT )
            // InternalKubeArchitect.g:908:5: lv_min_2_0= RULE_INT
            {
            lv_min_2_0=(Token)match(input,RULE_INT,FOLLOW_28); 

            					newLeafNode(lv_min_2_0, grammarAccess.getAutoscalerAccess().getMinINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutoscalerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"min",
            						lv_min_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,31,FOLLOW_13); 

            			newLeafNode(otherlv_3, grammarAccess.getAutoscalerAccess().getMaxKeyword_3());
            		
            // InternalKubeArchitect.g:928:3: ( (lv_max_4_0= RULE_INT ) )
            // InternalKubeArchitect.g:929:4: (lv_max_4_0= RULE_INT )
            {
            // InternalKubeArchitect.g:929:4: (lv_max_4_0= RULE_INT )
            // InternalKubeArchitect.g:930:5: lv_max_4_0= RULE_INT
            {
            lv_max_4_0=(Token)match(input,RULE_INT,FOLLOW_29); 

            					newLeafNode(lv_max_4_0, grammarAccess.getAutoscalerAccess().getMaxINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutoscalerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"max",
            						lv_max_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,32,FOLLOW_13); 

            			newLeafNode(otherlv_5, grammarAccess.getAutoscalerAccess().getCpuPercentKeyword_5());
            		
            // InternalKubeArchitect.g:950:3: ( (lv_cpuPercent_6_0= RULE_INT ) )
            // InternalKubeArchitect.g:951:4: (lv_cpuPercent_6_0= RULE_INT )
            {
            // InternalKubeArchitect.g:951:4: (lv_cpuPercent_6_0= RULE_INT )
            // InternalKubeArchitect.g:952:5: lv_cpuPercent_6_0= RULE_INT
            {
            lv_cpuPercent_6_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_cpuPercent_6_0, grammarAccess.getAutoscalerAccess().getCpuPercentINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutoscalerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"cpuPercent",
            						lv_cpuPercent_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAutoscaler"


    // $ANTLR start "entryRuleIngress"
    // InternalKubeArchitect.g:972:1: entryRuleIngress returns [EObject current=null] : iv_ruleIngress= ruleIngress EOF ;
    public final EObject entryRuleIngress() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIngress = null;


        try {
            // InternalKubeArchitect.g:972:48: (iv_ruleIngress= ruleIngress EOF )
            // InternalKubeArchitect.g:973:2: iv_ruleIngress= ruleIngress EOF
            {
             newCompositeNode(grammarAccess.getIngressRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIngress=ruleIngress();

            state._fsp--;

             current =iv_ruleIngress; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIngress"


    // $ANTLR start "ruleIngress"
    // InternalKubeArchitect.g:979:1: ruleIngress returns [EObject current=null] : (otherlv_0= 'ingress' otherlv_1= 'host' ( (lv_host_2_0= RULE_STRING ) ) (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )? ) ;
    public final EObject ruleIngress() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_host_2_0=null;
        Token otherlv_3=null;
        Token lv_tls_4_0=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:985:2: ( (otherlv_0= 'ingress' otherlv_1= 'host' ( (lv_host_2_0= RULE_STRING ) ) (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )? ) )
            // InternalKubeArchitect.g:986:2: (otherlv_0= 'ingress' otherlv_1= 'host' ( (lv_host_2_0= RULE_STRING ) ) (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )? )
            {
            // InternalKubeArchitect.g:986:2: (otherlv_0= 'ingress' otherlv_1= 'host' ( (lv_host_2_0= RULE_STRING ) ) (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )? )
            // InternalKubeArchitect.g:987:3: otherlv_0= 'ingress' otherlv_1= 'host' ( (lv_host_2_0= RULE_STRING ) ) (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )?
            {
            otherlv_0=(Token)match(input,33,FOLLOW_30); 

            			newLeafNode(otherlv_0, grammarAccess.getIngressAccess().getIngressKeyword_0());
            		
            otherlv_1=(Token)match(input,34,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getIngressAccess().getHostKeyword_1());
            		
            // InternalKubeArchitect.g:995:3: ( (lv_host_2_0= RULE_STRING ) )
            // InternalKubeArchitect.g:996:4: (lv_host_2_0= RULE_STRING )
            {
            // InternalKubeArchitect.g:996:4: (lv_host_2_0= RULE_STRING )
            // InternalKubeArchitect.g:997:5: lv_host_2_0= RULE_STRING
            {
            lv_host_2_0=(Token)match(input,RULE_STRING,FOLLOW_31); 

            					newLeafNode(lv_host_2_0, grammarAccess.getIngressAccess().getHostSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIngressRule());
            					}
            					setWithLastConsumed(
            						current,
            						"host",
            						lv_host_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalKubeArchitect.g:1013:3: (otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) ) )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==35) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalKubeArchitect.g:1014:4: otherlv_3= 'tls' ( (lv_tls_4_0= RULE_BOOLEAN ) )
                    {
                    otherlv_3=(Token)match(input,35,FOLLOW_32); 

                    				newLeafNode(otherlv_3, grammarAccess.getIngressAccess().getTlsKeyword_3_0());
                    			
                    // InternalKubeArchitect.g:1018:4: ( (lv_tls_4_0= RULE_BOOLEAN ) )
                    // InternalKubeArchitect.g:1019:5: (lv_tls_4_0= RULE_BOOLEAN )
                    {
                    // InternalKubeArchitect.g:1019:5: (lv_tls_4_0= RULE_BOOLEAN )
                    // InternalKubeArchitect.g:1020:6: lv_tls_4_0= RULE_BOOLEAN
                    {
                    lv_tls_4_0=(Token)match(input,RULE_BOOLEAN,FOLLOW_2); 

                    						newLeafNode(lv_tls_4_0, grammarAccess.getIngressAccess().getTlsBOOLEANTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getIngressRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"tls",
                    							lv_tls_4_0,
                    							"org.kubearchitect.KubeArchitect.BOOLEAN");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIngress"


    // $ANTLR start "entryRuleSecretRef"
    // InternalKubeArchitect.g:1041:1: entryRuleSecretRef returns [EObject current=null] : iv_ruleSecretRef= ruleSecretRef EOF ;
    public final EObject entryRuleSecretRef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSecretRef = null;


        try {
            // InternalKubeArchitect.g:1041:50: (iv_ruleSecretRef= ruleSecretRef EOF )
            // InternalKubeArchitect.g:1042:2: iv_ruleSecretRef= ruleSecretRef EOF
            {
             newCompositeNode(grammarAccess.getSecretRefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSecretRef=ruleSecretRef();

            state._fsp--;

             current =iv_ruleSecretRef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSecretRef"


    // $ANTLR start "ruleSecretRef"
    // InternalKubeArchitect.g:1048:1: ruleSecretRef returns [EObject current=null] : (otherlv_0= 'secretRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'secretName:' ( (lv_secretName_3_0= RULE_ID ) ) otherlv_4= 'key:' ( (lv_key_5_0= RULE_ID ) ) ) ;
    public final EObject ruleSecretRef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_secretName_3_0=null;
        Token otherlv_4=null;
        Token lv_key_5_0=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:1054:2: ( (otherlv_0= 'secretRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'secretName:' ( (lv_secretName_3_0= RULE_ID ) ) otherlv_4= 'key:' ( (lv_key_5_0= RULE_ID ) ) ) )
            // InternalKubeArchitect.g:1055:2: (otherlv_0= 'secretRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'secretName:' ( (lv_secretName_3_0= RULE_ID ) ) otherlv_4= 'key:' ( (lv_key_5_0= RULE_ID ) ) )
            {
            // InternalKubeArchitect.g:1055:2: (otherlv_0= 'secretRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'secretName:' ( (lv_secretName_3_0= RULE_ID ) ) otherlv_4= 'key:' ( (lv_key_5_0= RULE_ID ) ) )
            // InternalKubeArchitect.g:1056:3: otherlv_0= 'secretRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'secretName:' ( (lv_secretName_3_0= RULE_ID ) ) otherlv_4= 'key:' ( (lv_key_5_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,36,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getSecretRefAccess().getSecretRefKeyword_0());
            		
            // InternalKubeArchitect.g:1060:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:1061:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:1061:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:1062:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_33); 

            					newLeafNode(lv_name_1_0, grammarAccess.getSecretRefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSecretRefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,37,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getSecretRefAccess().getSecretNameKeyword_2());
            		
            // InternalKubeArchitect.g:1082:3: ( (lv_secretName_3_0= RULE_ID ) )
            // InternalKubeArchitect.g:1083:4: (lv_secretName_3_0= RULE_ID )
            {
            // InternalKubeArchitect.g:1083:4: (lv_secretName_3_0= RULE_ID )
            // InternalKubeArchitect.g:1084:5: lv_secretName_3_0= RULE_ID
            {
            lv_secretName_3_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_secretName_3_0, grammarAccess.getSecretRefAccess().getSecretNameIDTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSecretRefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"secretName",
            						lv_secretName_3_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_4=(Token)match(input,38,FOLLOW_4); 

            			newLeafNode(otherlv_4, grammarAccess.getSecretRefAccess().getKeyKeyword_4());
            		
            // InternalKubeArchitect.g:1104:3: ( (lv_key_5_0= RULE_ID ) )
            // InternalKubeArchitect.g:1105:4: (lv_key_5_0= RULE_ID )
            {
            // InternalKubeArchitect.g:1105:4: (lv_key_5_0= RULE_ID )
            // InternalKubeArchitect.g:1106:5: lv_key_5_0= RULE_ID
            {
            lv_key_5_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(lv_key_5_0, grammarAccess.getSecretRefAccess().getKeyIDTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSecretRefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_5_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSecretRef"


    // $ANTLR start "entryRuleConfigMapRef"
    // InternalKubeArchitect.g:1126:1: entryRuleConfigMapRef returns [EObject current=null] : iv_ruleConfigMapRef= ruleConfigMapRef EOF ;
    public final EObject entryRuleConfigMapRef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigMapRef = null;


        try {
            // InternalKubeArchitect.g:1126:53: (iv_ruleConfigMapRef= ruleConfigMapRef EOF )
            // InternalKubeArchitect.g:1127:2: iv_ruleConfigMapRef= ruleConfigMapRef EOF
            {
             newCompositeNode(grammarAccess.getConfigMapRefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConfigMapRef=ruleConfigMapRef();

            state._fsp--;

             current =iv_ruleConfigMapRef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConfigMapRef"


    // $ANTLR start "ruleConfigMapRef"
    // InternalKubeArchitect.g:1133:1: ruleConfigMapRef returns [EObject current=null] : (otherlv_0= 'configMapRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'configName:' ( (lv_configName_3_0= RULE_ID ) ) ) ;
    public final EObject ruleConfigMapRef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_configName_3_0=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:1139:2: ( (otherlv_0= 'configMapRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'configName:' ( (lv_configName_3_0= RULE_ID ) ) ) )
            // InternalKubeArchitect.g:1140:2: (otherlv_0= 'configMapRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'configName:' ( (lv_configName_3_0= RULE_ID ) ) )
            {
            // InternalKubeArchitect.g:1140:2: (otherlv_0= 'configMapRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'configName:' ( (lv_configName_3_0= RULE_ID ) ) )
            // InternalKubeArchitect.g:1141:3: otherlv_0= 'configMapRef' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'configName:' ( (lv_configName_3_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,39,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getConfigMapRefAccess().getConfigMapRefKeyword_0());
            		
            // InternalKubeArchitect.g:1145:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalKubeArchitect.g:1146:4: (lv_name_1_0= RULE_ID )
            {
            // InternalKubeArchitect.g:1146:4: (lv_name_1_0= RULE_ID )
            // InternalKubeArchitect.g:1147:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_35); 

            					newLeafNode(lv_name_1_0, grammarAccess.getConfigMapRefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConfigMapRefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,40,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getConfigMapRefAccess().getConfigNameKeyword_2());
            		
            // InternalKubeArchitect.g:1167:3: ( (lv_configName_3_0= RULE_ID ) )
            // InternalKubeArchitect.g:1168:4: (lv_configName_3_0= RULE_ID )
            {
            // InternalKubeArchitect.g:1168:4: (lv_configName_3_0= RULE_ID )
            // InternalKubeArchitect.g:1169:5: lv_configName_3_0= RULE_ID
            {
            lv_configName_3_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(lv_configName_3_0, grammarAccess.getConfigMapRefAccess().getConfigNameIDTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConfigMapRefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"configName",
            						lv_configName_3_0,
            						"org.kubearchitect.KubeArchitect.ID");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConfigMapRef"


    // $ANTLR start "ruleServiceType"
    // InternalKubeArchitect.g:1189:1: ruleServiceType returns [Enumerator current=null] : ( (enumLiteral_0= 'ClusterIP' ) | (enumLiteral_1= 'NodePort' ) | (enumLiteral_2= 'LoadBalancer' ) ) ;
    public final Enumerator ruleServiceType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalKubeArchitect.g:1195:2: ( ( (enumLiteral_0= 'ClusterIP' ) | (enumLiteral_1= 'NodePort' ) | (enumLiteral_2= 'LoadBalancer' ) ) )
            // InternalKubeArchitect.g:1196:2: ( (enumLiteral_0= 'ClusterIP' ) | (enumLiteral_1= 'NodePort' ) | (enumLiteral_2= 'LoadBalancer' ) )
            {
            // InternalKubeArchitect.g:1196:2: ( (enumLiteral_0= 'ClusterIP' ) | (enumLiteral_1= 'NodePort' ) | (enumLiteral_2= 'LoadBalancer' ) )
            int alt21=3;
            switch ( input.LA(1) ) {
            case 41:
                {
                alt21=1;
                }
                break;
            case 42:
                {
                alt21=2;
                }
                break;
            case 43:
                {
                alt21=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }

            switch (alt21) {
                case 1 :
                    // InternalKubeArchitect.g:1197:3: (enumLiteral_0= 'ClusterIP' )
                    {
                    // InternalKubeArchitect.g:1197:3: (enumLiteral_0= 'ClusterIP' )
                    // InternalKubeArchitect.g:1198:4: enumLiteral_0= 'ClusterIP'
                    {
                    enumLiteral_0=(Token)match(input,41,FOLLOW_2); 

                    				current = grammarAccess.getServiceTypeAccess().getClusterIPEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getServiceTypeAccess().getClusterIPEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:1205:3: (enumLiteral_1= 'NodePort' )
                    {
                    // InternalKubeArchitect.g:1205:3: (enumLiteral_1= 'NodePort' )
                    // InternalKubeArchitect.g:1206:4: enumLiteral_1= 'NodePort'
                    {
                    enumLiteral_1=(Token)match(input,42,FOLLOW_2); 

                    				current = grammarAccess.getServiceTypeAccess().getNodePortEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getServiceTypeAccess().getNodePortEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalKubeArchitect.g:1213:3: (enumLiteral_2= 'LoadBalancer' )
                    {
                    // InternalKubeArchitect.g:1213:3: (enumLiteral_2= 'LoadBalancer' )
                    // InternalKubeArchitect.g:1214:4: enumLiteral_2= 'LoadBalancer'
                    {
                    enumLiteral_2=(Token)match(input,43,FOLLOW_2); 

                    				current = grammarAccess.getServiceTypeAccess().getLoadBalancerEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getServiceTypeAccess().getLoadBalancerEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleServiceType"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000001002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000128020L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x000000022012C020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000020004000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x00000000004C0000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x00000090014C4000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000009000004000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000008000004000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001004000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000004800002L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000004000002L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x00000E0000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000000800002L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000018004000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000010004000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000800000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000000080L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000010000000000L});

}