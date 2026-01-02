package org.kubearchitect.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.kubearchitect.services.KubeArchitectGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalKubeArchitectParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_BOOLEAN", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'ClusterIP'", "'NodePort'", "'LoadBalancer'", "'app'", "'{'", "'}'", "'label'", "'='", "'deployment'", "'image'", "'replicas'", "'stateful'", "'storage'", "'container'", "'port'", "'service'", "'type'", "'resources'", "'cpu'", "'mem'", "'hpa'", "'min'", "'max'", "'cpuPercent'", "'ingress'", "'host'", "'tls'", "'secretRef'", "'secretName:'", "'key:'", "'configMapRef'", "'configName:'"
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

    	public void setGrammarAccess(KubeArchitectGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleModel"
    // InternalKubeArchitect.g:53:1: entryRuleModel : ruleModel EOF ;
    public final void entryRuleModel() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:54:1: ( ruleModel EOF )
            // InternalKubeArchitect.g:55:1: ruleModel EOF
            {
             before(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            ruleModel();

            state._fsp--;

             after(grammarAccess.getModelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalKubeArchitect.g:62:1: ruleModel : ( ( rule__Model__AppsAssignment )* ) ;
    public final void ruleModel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:66:2: ( ( ( rule__Model__AppsAssignment )* ) )
            // InternalKubeArchitect.g:67:2: ( ( rule__Model__AppsAssignment )* )
            {
            // InternalKubeArchitect.g:67:2: ( ( rule__Model__AppsAssignment )* )
            // InternalKubeArchitect.g:68:3: ( rule__Model__AppsAssignment )*
            {
             before(grammarAccess.getModelAccess().getAppsAssignment()); 
            // InternalKubeArchitect.g:69:3: ( rule__Model__AppsAssignment )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==15) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalKubeArchitect.g:69:4: rule__Model__AppsAssignment
            	    {
            	    pushFollow(FOLLOW_3);
            	    rule__Model__AppsAssignment();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

             after(grammarAccess.getModelAccess().getAppsAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleApp"
    // InternalKubeArchitect.g:78:1: entryRuleApp : ruleApp EOF ;
    public final void entryRuleApp() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:79:1: ( ruleApp EOF )
            // InternalKubeArchitect.g:80:1: ruleApp EOF
            {
             before(grammarAccess.getAppRule()); 
            pushFollow(FOLLOW_1);
            ruleApp();

            state._fsp--;

             after(grammarAccess.getAppRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleApp"


    // $ANTLR start "ruleApp"
    // InternalKubeArchitect.g:87:1: ruleApp : ( ( rule__App__Group__0 ) ) ;
    public final void ruleApp() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:91:2: ( ( ( rule__App__Group__0 ) ) )
            // InternalKubeArchitect.g:92:2: ( ( rule__App__Group__0 ) )
            {
            // InternalKubeArchitect.g:92:2: ( ( rule__App__Group__0 ) )
            // InternalKubeArchitect.g:93:3: ( rule__App__Group__0 )
            {
             before(grammarAccess.getAppAccess().getGroup()); 
            // InternalKubeArchitect.g:94:3: ( rule__App__Group__0 )
            // InternalKubeArchitect.g:94:4: rule__App__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__App__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAppAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleApp"


    // $ANTLR start "entryRuleLabel"
    // InternalKubeArchitect.g:103:1: entryRuleLabel : ruleLabel EOF ;
    public final void entryRuleLabel() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:104:1: ( ruleLabel EOF )
            // InternalKubeArchitect.g:105:1: ruleLabel EOF
            {
             before(grammarAccess.getLabelRule()); 
            pushFollow(FOLLOW_1);
            ruleLabel();

            state._fsp--;

             after(grammarAccess.getLabelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleLabel"


    // $ANTLR start "ruleLabel"
    // InternalKubeArchitect.g:112:1: ruleLabel : ( ( rule__Label__Group__0 ) ) ;
    public final void ruleLabel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:116:2: ( ( ( rule__Label__Group__0 ) ) )
            // InternalKubeArchitect.g:117:2: ( ( rule__Label__Group__0 ) )
            {
            // InternalKubeArchitect.g:117:2: ( ( rule__Label__Group__0 ) )
            // InternalKubeArchitect.g:118:3: ( rule__Label__Group__0 )
            {
             before(grammarAccess.getLabelAccess().getGroup()); 
            // InternalKubeArchitect.g:119:3: ( rule__Label__Group__0 )
            // InternalKubeArchitect.g:119:4: rule__Label__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Label__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getLabelAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleLabel"


    // $ANTLR start "entryRuleComponent"
    // InternalKubeArchitect.g:128:1: entryRuleComponent : ruleComponent EOF ;
    public final void entryRuleComponent() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:129:1: ( ruleComponent EOF )
            // InternalKubeArchitect.g:130:1: ruleComponent EOF
            {
             before(grammarAccess.getComponentRule()); 
            pushFollow(FOLLOW_1);
            ruleComponent();

            state._fsp--;

             after(grammarAccess.getComponentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleComponent"


    // $ANTLR start "ruleComponent"
    // InternalKubeArchitect.g:137:1: ruleComponent : ( ( rule__Component__Alternatives ) ) ;
    public final void ruleComponent() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:141:2: ( ( ( rule__Component__Alternatives ) ) )
            // InternalKubeArchitect.g:142:2: ( ( rule__Component__Alternatives ) )
            {
            // InternalKubeArchitect.g:142:2: ( ( rule__Component__Alternatives ) )
            // InternalKubeArchitect.g:143:3: ( rule__Component__Alternatives )
            {
             before(grammarAccess.getComponentAccess().getAlternatives()); 
            // InternalKubeArchitect.g:144:3: ( rule__Component__Alternatives )
            // InternalKubeArchitect.g:144:4: rule__Component__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Component__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getComponentAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleComponent"


    // $ANTLR start "entryRuleDeployment"
    // InternalKubeArchitect.g:153:1: entryRuleDeployment : ruleDeployment EOF ;
    public final void entryRuleDeployment() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:154:1: ( ruleDeployment EOF )
            // InternalKubeArchitect.g:155:1: ruleDeployment EOF
            {
             before(grammarAccess.getDeploymentRule()); 
            pushFollow(FOLLOW_1);
            ruleDeployment();

            state._fsp--;

             after(grammarAccess.getDeploymentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDeployment"


    // $ANTLR start "ruleDeployment"
    // InternalKubeArchitect.g:162:1: ruleDeployment : ( ( rule__Deployment__Group__0 ) ) ;
    public final void ruleDeployment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:166:2: ( ( ( rule__Deployment__Group__0 ) ) )
            // InternalKubeArchitect.g:167:2: ( ( rule__Deployment__Group__0 ) )
            {
            // InternalKubeArchitect.g:167:2: ( ( rule__Deployment__Group__0 ) )
            // InternalKubeArchitect.g:168:3: ( rule__Deployment__Group__0 )
            {
             before(grammarAccess.getDeploymentAccess().getGroup()); 
            // InternalKubeArchitect.g:169:3: ( rule__Deployment__Group__0 )
            // InternalKubeArchitect.g:169:4: rule__Deployment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDeploymentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDeployment"


    // $ANTLR start "entryRuleStateful"
    // InternalKubeArchitect.g:178:1: entryRuleStateful : ruleStateful EOF ;
    public final void entryRuleStateful() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:179:1: ( ruleStateful EOF )
            // InternalKubeArchitect.g:180:1: ruleStateful EOF
            {
             before(grammarAccess.getStatefulRule()); 
            pushFollow(FOLLOW_1);
            ruleStateful();

            state._fsp--;

             after(grammarAccess.getStatefulRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleStateful"


    // $ANTLR start "ruleStateful"
    // InternalKubeArchitect.g:187:1: ruleStateful : ( ( rule__Stateful__Group__0 ) ) ;
    public final void ruleStateful() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:191:2: ( ( ( rule__Stateful__Group__0 ) ) )
            // InternalKubeArchitect.g:192:2: ( ( rule__Stateful__Group__0 ) )
            {
            // InternalKubeArchitect.g:192:2: ( ( rule__Stateful__Group__0 ) )
            // InternalKubeArchitect.g:193:3: ( rule__Stateful__Group__0 )
            {
             before(grammarAccess.getStatefulAccess().getGroup()); 
            // InternalKubeArchitect.g:194:3: ( rule__Stateful__Group__0 )
            // InternalKubeArchitect.g:194:4: rule__Stateful__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Stateful__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getStatefulAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleStateful"


    // $ANTLR start "entryRuleContainer"
    // InternalKubeArchitect.g:203:1: entryRuleContainer : ruleContainer EOF ;
    public final void entryRuleContainer() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:204:1: ( ruleContainer EOF )
            // InternalKubeArchitect.g:205:1: ruleContainer EOF
            {
             before(grammarAccess.getContainerRule()); 
            pushFollow(FOLLOW_1);
            ruleContainer();

            state._fsp--;

             after(grammarAccess.getContainerRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleContainer"


    // $ANTLR start "ruleContainer"
    // InternalKubeArchitect.g:212:1: ruleContainer : ( ( rule__Container__Group__0 ) ) ;
    public final void ruleContainer() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:216:2: ( ( ( rule__Container__Group__0 ) ) )
            // InternalKubeArchitect.g:217:2: ( ( rule__Container__Group__0 ) )
            {
            // InternalKubeArchitect.g:217:2: ( ( rule__Container__Group__0 ) )
            // InternalKubeArchitect.g:218:3: ( rule__Container__Group__0 )
            {
             before(grammarAccess.getContainerAccess().getGroup()); 
            // InternalKubeArchitect.g:219:3: ( rule__Container__Group__0 )
            // InternalKubeArchitect.g:219:4: rule__Container__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Container__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getContainerAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleContainer"


    // $ANTLR start "entryRuleService"
    // InternalKubeArchitect.g:228:1: entryRuleService : ruleService EOF ;
    public final void entryRuleService() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:229:1: ( ruleService EOF )
            // InternalKubeArchitect.g:230:1: ruleService EOF
            {
             before(grammarAccess.getServiceRule()); 
            pushFollow(FOLLOW_1);
            ruleService();

            state._fsp--;

             after(grammarAccess.getServiceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleService"


    // $ANTLR start "ruleService"
    // InternalKubeArchitect.g:237:1: ruleService : ( ( rule__Service__Group__0 ) ) ;
    public final void ruleService() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:241:2: ( ( ( rule__Service__Group__0 ) ) )
            // InternalKubeArchitect.g:242:2: ( ( rule__Service__Group__0 ) )
            {
            // InternalKubeArchitect.g:242:2: ( ( rule__Service__Group__0 ) )
            // InternalKubeArchitect.g:243:3: ( rule__Service__Group__0 )
            {
             before(grammarAccess.getServiceAccess().getGroup()); 
            // InternalKubeArchitect.g:244:3: ( rule__Service__Group__0 )
            // InternalKubeArchitect.g:244:4: rule__Service__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleService"


    // $ANTLR start "entryRuleResources"
    // InternalKubeArchitect.g:253:1: entryRuleResources : ruleResources EOF ;
    public final void entryRuleResources() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:254:1: ( ruleResources EOF )
            // InternalKubeArchitect.g:255:1: ruleResources EOF
            {
             before(grammarAccess.getResourcesRule()); 
            pushFollow(FOLLOW_1);
            ruleResources();

            state._fsp--;

             after(grammarAccess.getResourcesRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleResources"


    // $ANTLR start "ruleResources"
    // InternalKubeArchitect.g:262:1: ruleResources : ( ( rule__Resources__Group__0 ) ) ;
    public final void ruleResources() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:266:2: ( ( ( rule__Resources__Group__0 ) ) )
            // InternalKubeArchitect.g:267:2: ( ( rule__Resources__Group__0 ) )
            {
            // InternalKubeArchitect.g:267:2: ( ( rule__Resources__Group__0 ) )
            // InternalKubeArchitect.g:268:3: ( rule__Resources__Group__0 )
            {
             before(grammarAccess.getResourcesAccess().getGroup()); 
            // InternalKubeArchitect.g:269:3: ( rule__Resources__Group__0 )
            // InternalKubeArchitect.g:269:4: rule__Resources__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Resources__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getResourcesAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleResources"


    // $ANTLR start "entryRuleAutoscaler"
    // InternalKubeArchitect.g:278:1: entryRuleAutoscaler : ruleAutoscaler EOF ;
    public final void entryRuleAutoscaler() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:279:1: ( ruleAutoscaler EOF )
            // InternalKubeArchitect.g:280:1: ruleAutoscaler EOF
            {
             before(grammarAccess.getAutoscalerRule()); 
            pushFollow(FOLLOW_1);
            ruleAutoscaler();

            state._fsp--;

             after(grammarAccess.getAutoscalerRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAutoscaler"


    // $ANTLR start "ruleAutoscaler"
    // InternalKubeArchitect.g:287:1: ruleAutoscaler : ( ( rule__Autoscaler__Group__0 ) ) ;
    public final void ruleAutoscaler() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:291:2: ( ( ( rule__Autoscaler__Group__0 ) ) )
            // InternalKubeArchitect.g:292:2: ( ( rule__Autoscaler__Group__0 ) )
            {
            // InternalKubeArchitect.g:292:2: ( ( rule__Autoscaler__Group__0 ) )
            // InternalKubeArchitect.g:293:3: ( rule__Autoscaler__Group__0 )
            {
             before(grammarAccess.getAutoscalerAccess().getGroup()); 
            // InternalKubeArchitect.g:294:3: ( rule__Autoscaler__Group__0 )
            // InternalKubeArchitect.g:294:4: rule__Autoscaler__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAutoscalerAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAutoscaler"


    // $ANTLR start "entryRuleIngress"
    // InternalKubeArchitect.g:303:1: entryRuleIngress : ruleIngress EOF ;
    public final void entryRuleIngress() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:304:1: ( ruleIngress EOF )
            // InternalKubeArchitect.g:305:1: ruleIngress EOF
            {
             before(grammarAccess.getIngressRule()); 
            pushFollow(FOLLOW_1);
            ruleIngress();

            state._fsp--;

             after(grammarAccess.getIngressRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleIngress"


    // $ANTLR start "ruleIngress"
    // InternalKubeArchitect.g:312:1: ruleIngress : ( ( rule__Ingress__Group__0 ) ) ;
    public final void ruleIngress() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:316:2: ( ( ( rule__Ingress__Group__0 ) ) )
            // InternalKubeArchitect.g:317:2: ( ( rule__Ingress__Group__0 ) )
            {
            // InternalKubeArchitect.g:317:2: ( ( rule__Ingress__Group__0 ) )
            // InternalKubeArchitect.g:318:3: ( rule__Ingress__Group__0 )
            {
             before(grammarAccess.getIngressAccess().getGroup()); 
            // InternalKubeArchitect.g:319:3: ( rule__Ingress__Group__0 )
            // InternalKubeArchitect.g:319:4: rule__Ingress__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Ingress__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getIngressAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleIngress"


    // $ANTLR start "entryRuleSecretRef"
    // InternalKubeArchitect.g:328:1: entryRuleSecretRef : ruleSecretRef EOF ;
    public final void entryRuleSecretRef() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:329:1: ( ruleSecretRef EOF )
            // InternalKubeArchitect.g:330:1: ruleSecretRef EOF
            {
             before(grammarAccess.getSecretRefRule()); 
            pushFollow(FOLLOW_1);
            ruleSecretRef();

            state._fsp--;

             after(grammarAccess.getSecretRefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSecretRef"


    // $ANTLR start "ruleSecretRef"
    // InternalKubeArchitect.g:337:1: ruleSecretRef : ( ( rule__SecretRef__Group__0 ) ) ;
    public final void ruleSecretRef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:341:2: ( ( ( rule__SecretRef__Group__0 ) ) )
            // InternalKubeArchitect.g:342:2: ( ( rule__SecretRef__Group__0 ) )
            {
            // InternalKubeArchitect.g:342:2: ( ( rule__SecretRef__Group__0 ) )
            // InternalKubeArchitect.g:343:3: ( rule__SecretRef__Group__0 )
            {
             before(grammarAccess.getSecretRefAccess().getGroup()); 
            // InternalKubeArchitect.g:344:3: ( rule__SecretRef__Group__0 )
            // InternalKubeArchitect.g:344:4: rule__SecretRef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSecretRefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSecretRef"


    // $ANTLR start "entryRuleConfigMapRef"
    // InternalKubeArchitect.g:353:1: entryRuleConfigMapRef : ruleConfigMapRef EOF ;
    public final void entryRuleConfigMapRef() throws RecognitionException {
        try {
            // InternalKubeArchitect.g:354:1: ( ruleConfigMapRef EOF )
            // InternalKubeArchitect.g:355:1: ruleConfigMapRef EOF
            {
             before(grammarAccess.getConfigMapRefRule()); 
            pushFollow(FOLLOW_1);
            ruleConfigMapRef();

            state._fsp--;

             after(grammarAccess.getConfigMapRefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleConfigMapRef"


    // $ANTLR start "ruleConfigMapRef"
    // InternalKubeArchitect.g:362:1: ruleConfigMapRef : ( ( rule__ConfigMapRef__Group__0 ) ) ;
    public final void ruleConfigMapRef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:366:2: ( ( ( rule__ConfigMapRef__Group__0 ) ) )
            // InternalKubeArchitect.g:367:2: ( ( rule__ConfigMapRef__Group__0 ) )
            {
            // InternalKubeArchitect.g:367:2: ( ( rule__ConfigMapRef__Group__0 ) )
            // InternalKubeArchitect.g:368:3: ( rule__ConfigMapRef__Group__0 )
            {
             before(grammarAccess.getConfigMapRefAccess().getGroup()); 
            // InternalKubeArchitect.g:369:3: ( rule__ConfigMapRef__Group__0 )
            // InternalKubeArchitect.g:369:4: rule__ConfigMapRef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConfigMapRefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConfigMapRef"


    // $ANTLR start "ruleServiceType"
    // InternalKubeArchitect.g:378:1: ruleServiceType : ( ( rule__ServiceType__Alternatives ) ) ;
    public final void ruleServiceType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:382:1: ( ( ( rule__ServiceType__Alternatives ) ) )
            // InternalKubeArchitect.g:383:2: ( ( rule__ServiceType__Alternatives ) )
            {
            // InternalKubeArchitect.g:383:2: ( ( rule__ServiceType__Alternatives ) )
            // InternalKubeArchitect.g:384:3: ( rule__ServiceType__Alternatives )
            {
             before(grammarAccess.getServiceTypeAccess().getAlternatives()); 
            // InternalKubeArchitect.g:385:3: ( rule__ServiceType__Alternatives )
            // InternalKubeArchitect.g:385:4: rule__ServiceType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ServiceType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getServiceTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleServiceType"


    // $ANTLR start "rule__Component__Alternatives"
    // InternalKubeArchitect.g:393:1: rule__Component__Alternatives : ( ( ruleDeployment ) | ( ruleStateful ) );
    public final void rule__Component__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:397:1: ( ( ruleDeployment ) | ( ruleStateful ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==20) ) {
                alt2=1;
            }
            else if ( (LA2_0==23) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalKubeArchitect.g:398:2: ( ruleDeployment )
                    {
                    // InternalKubeArchitect.g:398:2: ( ruleDeployment )
                    // InternalKubeArchitect.g:399:3: ruleDeployment
                    {
                     before(grammarAccess.getComponentAccess().getDeploymentParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleDeployment();

                    state._fsp--;

                     after(grammarAccess.getComponentAccess().getDeploymentParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:404:2: ( ruleStateful )
                    {
                    // InternalKubeArchitect.g:404:2: ( ruleStateful )
                    // InternalKubeArchitect.g:405:3: ruleStateful
                    {
                     before(grammarAccess.getComponentAccess().getStatefulParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleStateful();

                    state._fsp--;

                     after(grammarAccess.getComponentAccess().getStatefulParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Component__Alternatives"


    // $ANTLR start "rule__ServiceType__Alternatives"
    // InternalKubeArchitect.g:414:1: rule__ServiceType__Alternatives : ( ( ( 'ClusterIP' ) ) | ( ( 'NodePort' ) ) | ( ( 'LoadBalancer' ) ) );
    public final void rule__ServiceType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:418:1: ( ( ( 'ClusterIP' ) ) | ( ( 'NodePort' ) ) | ( ( 'LoadBalancer' ) ) )
            int alt3=3;
            switch ( input.LA(1) ) {
            case 12:
                {
                alt3=1;
                }
                break;
            case 13:
                {
                alt3=2;
                }
                break;
            case 14:
                {
                alt3=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalKubeArchitect.g:419:2: ( ( 'ClusterIP' ) )
                    {
                    // InternalKubeArchitect.g:419:2: ( ( 'ClusterIP' ) )
                    // InternalKubeArchitect.g:420:3: ( 'ClusterIP' )
                    {
                     before(grammarAccess.getServiceTypeAccess().getClusterIPEnumLiteralDeclaration_0()); 
                    // InternalKubeArchitect.g:421:3: ( 'ClusterIP' )
                    // InternalKubeArchitect.g:421:4: 'ClusterIP'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getServiceTypeAccess().getClusterIPEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalKubeArchitect.g:425:2: ( ( 'NodePort' ) )
                    {
                    // InternalKubeArchitect.g:425:2: ( ( 'NodePort' ) )
                    // InternalKubeArchitect.g:426:3: ( 'NodePort' )
                    {
                     before(grammarAccess.getServiceTypeAccess().getNodePortEnumLiteralDeclaration_1()); 
                    // InternalKubeArchitect.g:427:3: ( 'NodePort' )
                    // InternalKubeArchitect.g:427:4: 'NodePort'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getServiceTypeAccess().getNodePortEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalKubeArchitect.g:431:2: ( ( 'LoadBalancer' ) )
                    {
                    // InternalKubeArchitect.g:431:2: ( ( 'LoadBalancer' ) )
                    // InternalKubeArchitect.g:432:3: ( 'LoadBalancer' )
                    {
                     before(grammarAccess.getServiceTypeAccess().getLoadBalancerEnumLiteralDeclaration_2()); 
                    // InternalKubeArchitect.g:433:3: ( 'LoadBalancer' )
                    // InternalKubeArchitect.g:433:4: 'LoadBalancer'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getServiceTypeAccess().getLoadBalancerEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ServiceType__Alternatives"


    // $ANTLR start "rule__App__Group__0"
    // InternalKubeArchitect.g:441:1: rule__App__Group__0 : rule__App__Group__0__Impl rule__App__Group__1 ;
    public final void rule__App__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:445:1: ( rule__App__Group__0__Impl rule__App__Group__1 )
            // InternalKubeArchitect.g:446:2: rule__App__Group__0__Impl rule__App__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__App__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__0"


    // $ANTLR start "rule__App__Group__0__Impl"
    // InternalKubeArchitect.g:453:1: rule__App__Group__0__Impl : ( 'app' ) ;
    public final void rule__App__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:457:1: ( ( 'app' ) )
            // InternalKubeArchitect.g:458:1: ( 'app' )
            {
            // InternalKubeArchitect.g:458:1: ( 'app' )
            // InternalKubeArchitect.g:459:2: 'app'
            {
             before(grammarAccess.getAppAccess().getAppKeyword_0()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getAppAccess().getAppKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__0__Impl"


    // $ANTLR start "rule__App__Group__1"
    // InternalKubeArchitect.g:468:1: rule__App__Group__1 : rule__App__Group__1__Impl rule__App__Group__2 ;
    public final void rule__App__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:472:1: ( rule__App__Group__1__Impl rule__App__Group__2 )
            // InternalKubeArchitect.g:473:2: rule__App__Group__1__Impl rule__App__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__App__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__1"


    // $ANTLR start "rule__App__Group__1__Impl"
    // InternalKubeArchitect.g:480:1: rule__App__Group__1__Impl : ( ( rule__App__NameAssignment_1 ) ) ;
    public final void rule__App__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:484:1: ( ( ( rule__App__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:485:1: ( ( rule__App__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:485:1: ( ( rule__App__NameAssignment_1 ) )
            // InternalKubeArchitect.g:486:2: ( rule__App__NameAssignment_1 )
            {
             before(grammarAccess.getAppAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:487:2: ( rule__App__NameAssignment_1 )
            // InternalKubeArchitect.g:487:3: rule__App__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__App__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getAppAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__1__Impl"


    // $ANTLR start "rule__App__Group__2"
    // InternalKubeArchitect.g:495:1: rule__App__Group__2 : rule__App__Group__2__Impl rule__App__Group__3 ;
    public final void rule__App__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:499:1: ( rule__App__Group__2__Impl rule__App__Group__3 )
            // InternalKubeArchitect.g:500:2: rule__App__Group__2__Impl rule__App__Group__3
            {
            pushFollow(FOLLOW_6);
            rule__App__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__2"


    // $ANTLR start "rule__App__Group__2__Impl"
    // InternalKubeArchitect.g:507:1: rule__App__Group__2__Impl : ( '{' ) ;
    public final void rule__App__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:511:1: ( ( '{' ) )
            // InternalKubeArchitect.g:512:1: ( '{' )
            {
            // InternalKubeArchitect.g:512:1: ( '{' )
            // InternalKubeArchitect.g:513:2: '{'
            {
             before(grammarAccess.getAppAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getAppAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__2__Impl"


    // $ANTLR start "rule__App__Group__3"
    // InternalKubeArchitect.g:522:1: rule__App__Group__3 : rule__App__Group__3__Impl rule__App__Group__4 ;
    public final void rule__App__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:526:1: ( rule__App__Group__3__Impl rule__App__Group__4 )
            // InternalKubeArchitect.g:527:2: rule__App__Group__3__Impl rule__App__Group__4
            {
            pushFollow(FOLLOW_6);
            rule__App__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__3"


    // $ANTLR start "rule__App__Group__3__Impl"
    // InternalKubeArchitect.g:534:1: rule__App__Group__3__Impl : ( ( rule__App__NamespaceAssignment_3 )? ) ;
    public final void rule__App__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:538:1: ( ( ( rule__App__NamespaceAssignment_3 )? ) )
            // InternalKubeArchitect.g:539:1: ( ( rule__App__NamespaceAssignment_3 )? )
            {
            // InternalKubeArchitect.g:539:1: ( ( rule__App__NamespaceAssignment_3 )? )
            // InternalKubeArchitect.g:540:2: ( rule__App__NamespaceAssignment_3 )?
            {
             before(grammarAccess.getAppAccess().getNamespaceAssignment_3()); 
            // InternalKubeArchitect.g:541:2: ( rule__App__NamespaceAssignment_3 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==RULE_STRING) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalKubeArchitect.g:541:3: rule__App__NamespaceAssignment_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__App__NamespaceAssignment_3();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAppAccess().getNamespaceAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__3__Impl"


    // $ANTLR start "rule__App__Group__4"
    // InternalKubeArchitect.g:549:1: rule__App__Group__4 : rule__App__Group__4__Impl rule__App__Group__5 ;
    public final void rule__App__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:553:1: ( rule__App__Group__4__Impl rule__App__Group__5 )
            // InternalKubeArchitect.g:554:2: rule__App__Group__4__Impl rule__App__Group__5
            {
            pushFollow(FOLLOW_6);
            rule__App__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__4"


    // $ANTLR start "rule__App__Group__4__Impl"
    // InternalKubeArchitect.g:561:1: rule__App__Group__4__Impl : ( ( rule__App__LabelsAssignment_4 )* ) ;
    public final void rule__App__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:565:1: ( ( ( rule__App__LabelsAssignment_4 )* ) )
            // InternalKubeArchitect.g:566:1: ( ( rule__App__LabelsAssignment_4 )* )
            {
            // InternalKubeArchitect.g:566:1: ( ( rule__App__LabelsAssignment_4 )* )
            // InternalKubeArchitect.g:567:2: ( rule__App__LabelsAssignment_4 )*
            {
             before(grammarAccess.getAppAccess().getLabelsAssignment_4()); 
            // InternalKubeArchitect.g:568:2: ( rule__App__LabelsAssignment_4 )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==18) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalKubeArchitect.g:568:3: rule__App__LabelsAssignment_4
            	    {
            	    pushFollow(FOLLOW_7);
            	    rule__App__LabelsAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

             after(grammarAccess.getAppAccess().getLabelsAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__4__Impl"


    // $ANTLR start "rule__App__Group__5"
    // InternalKubeArchitect.g:576:1: rule__App__Group__5 : rule__App__Group__5__Impl rule__App__Group__6 ;
    public final void rule__App__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:580:1: ( rule__App__Group__5__Impl rule__App__Group__6 )
            // InternalKubeArchitect.g:581:2: rule__App__Group__5__Impl rule__App__Group__6
            {
            pushFollow(FOLLOW_8);
            rule__App__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__5"


    // $ANTLR start "rule__App__Group__5__Impl"
    // InternalKubeArchitect.g:588:1: rule__App__Group__5__Impl : ( ( ( rule__App__ComponentsAssignment_5 ) ) ( ( rule__App__ComponentsAssignment_5 )* ) ) ;
    public final void rule__App__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:592:1: ( ( ( ( rule__App__ComponentsAssignment_5 ) ) ( ( rule__App__ComponentsAssignment_5 )* ) ) )
            // InternalKubeArchitect.g:593:1: ( ( ( rule__App__ComponentsAssignment_5 ) ) ( ( rule__App__ComponentsAssignment_5 )* ) )
            {
            // InternalKubeArchitect.g:593:1: ( ( ( rule__App__ComponentsAssignment_5 ) ) ( ( rule__App__ComponentsAssignment_5 )* ) )
            // InternalKubeArchitect.g:594:2: ( ( rule__App__ComponentsAssignment_5 ) ) ( ( rule__App__ComponentsAssignment_5 )* )
            {
            // InternalKubeArchitect.g:594:2: ( ( rule__App__ComponentsAssignment_5 ) )
            // InternalKubeArchitect.g:595:3: ( rule__App__ComponentsAssignment_5 )
            {
             before(grammarAccess.getAppAccess().getComponentsAssignment_5()); 
            // InternalKubeArchitect.g:596:3: ( rule__App__ComponentsAssignment_5 )
            // InternalKubeArchitect.g:596:4: rule__App__ComponentsAssignment_5
            {
            pushFollow(FOLLOW_9);
            rule__App__ComponentsAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getAppAccess().getComponentsAssignment_5()); 

            }

            // InternalKubeArchitect.g:599:2: ( ( rule__App__ComponentsAssignment_5 )* )
            // InternalKubeArchitect.g:600:3: ( rule__App__ComponentsAssignment_5 )*
            {
             before(grammarAccess.getAppAccess().getComponentsAssignment_5()); 
            // InternalKubeArchitect.g:601:3: ( rule__App__ComponentsAssignment_5 )*
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==20||LA6_0==23) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalKubeArchitect.g:601:4: rule__App__ComponentsAssignment_5
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__App__ComponentsAssignment_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop6;
                }
            } while (true);

             after(grammarAccess.getAppAccess().getComponentsAssignment_5()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__5__Impl"


    // $ANTLR start "rule__App__Group__6"
    // InternalKubeArchitect.g:610:1: rule__App__Group__6 : rule__App__Group__6__Impl rule__App__Group__7 ;
    public final void rule__App__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:614:1: ( rule__App__Group__6__Impl rule__App__Group__7 )
            // InternalKubeArchitect.g:615:2: rule__App__Group__6__Impl rule__App__Group__7
            {
            pushFollow(FOLLOW_8);
            rule__App__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__6"


    // $ANTLR start "rule__App__Group__6__Impl"
    // InternalKubeArchitect.g:622:1: rule__App__Group__6__Impl : ( ( rule__App__IngressAssignment_6 )? ) ;
    public final void rule__App__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:626:1: ( ( ( rule__App__IngressAssignment_6 )? ) )
            // InternalKubeArchitect.g:627:1: ( ( rule__App__IngressAssignment_6 )? )
            {
            // InternalKubeArchitect.g:627:1: ( ( rule__App__IngressAssignment_6 )? )
            // InternalKubeArchitect.g:628:2: ( rule__App__IngressAssignment_6 )?
            {
             before(grammarAccess.getAppAccess().getIngressAssignment_6()); 
            // InternalKubeArchitect.g:629:2: ( rule__App__IngressAssignment_6 )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==36) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalKubeArchitect.g:629:3: rule__App__IngressAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__App__IngressAssignment_6();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAppAccess().getIngressAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__6__Impl"


    // $ANTLR start "rule__App__Group__7"
    // InternalKubeArchitect.g:637:1: rule__App__Group__7 : rule__App__Group__7__Impl rule__App__Group__8 ;
    public final void rule__App__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:641:1: ( rule__App__Group__7__Impl rule__App__Group__8 )
            // InternalKubeArchitect.g:642:2: rule__App__Group__7__Impl rule__App__Group__8
            {
            pushFollow(FOLLOW_8);
            rule__App__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__App__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__7"


    // $ANTLR start "rule__App__Group__7__Impl"
    // InternalKubeArchitect.g:649:1: rule__App__Group__7__Impl : ( ( rule__App__AutoscalerAssignment_7 )? ) ;
    public final void rule__App__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:653:1: ( ( ( rule__App__AutoscalerAssignment_7 )? ) )
            // InternalKubeArchitect.g:654:1: ( ( rule__App__AutoscalerAssignment_7 )? )
            {
            // InternalKubeArchitect.g:654:1: ( ( rule__App__AutoscalerAssignment_7 )? )
            // InternalKubeArchitect.g:655:2: ( rule__App__AutoscalerAssignment_7 )?
            {
             before(grammarAccess.getAppAccess().getAutoscalerAssignment_7()); 
            // InternalKubeArchitect.g:656:2: ( rule__App__AutoscalerAssignment_7 )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==32) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalKubeArchitect.g:656:3: rule__App__AutoscalerAssignment_7
                    {
                    pushFollow(FOLLOW_2);
                    rule__App__AutoscalerAssignment_7();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAppAccess().getAutoscalerAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__7__Impl"


    // $ANTLR start "rule__App__Group__8"
    // InternalKubeArchitect.g:664:1: rule__App__Group__8 : rule__App__Group__8__Impl ;
    public final void rule__App__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:668:1: ( rule__App__Group__8__Impl )
            // InternalKubeArchitect.g:669:2: rule__App__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__App__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__8"


    // $ANTLR start "rule__App__Group__8__Impl"
    // InternalKubeArchitect.g:675:1: rule__App__Group__8__Impl : ( '}' ) ;
    public final void rule__App__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:679:1: ( ( '}' ) )
            // InternalKubeArchitect.g:680:1: ( '}' )
            {
            // InternalKubeArchitect.g:680:1: ( '}' )
            // InternalKubeArchitect.g:681:2: '}'
            {
             before(grammarAccess.getAppAccess().getRightCurlyBracketKeyword_8()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getAppAccess().getRightCurlyBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__Group__8__Impl"


    // $ANTLR start "rule__Label__Group__0"
    // InternalKubeArchitect.g:691:1: rule__Label__Group__0 : rule__Label__Group__0__Impl rule__Label__Group__1 ;
    public final void rule__Label__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:695:1: ( rule__Label__Group__0__Impl rule__Label__Group__1 )
            // InternalKubeArchitect.g:696:2: rule__Label__Group__0__Impl rule__Label__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Label__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Label__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__0"


    // $ANTLR start "rule__Label__Group__0__Impl"
    // InternalKubeArchitect.g:703:1: rule__Label__Group__0__Impl : ( 'label' ) ;
    public final void rule__Label__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:707:1: ( ( 'label' ) )
            // InternalKubeArchitect.g:708:1: ( 'label' )
            {
            // InternalKubeArchitect.g:708:1: ( 'label' )
            // InternalKubeArchitect.g:709:2: 'label'
            {
             before(grammarAccess.getLabelAccess().getLabelKeyword_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getLabelKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__0__Impl"


    // $ANTLR start "rule__Label__Group__1"
    // InternalKubeArchitect.g:718:1: rule__Label__Group__1 : rule__Label__Group__1__Impl rule__Label__Group__2 ;
    public final void rule__Label__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:722:1: ( rule__Label__Group__1__Impl rule__Label__Group__2 )
            // InternalKubeArchitect.g:723:2: rule__Label__Group__1__Impl rule__Label__Group__2
            {
            pushFollow(FOLLOW_10);
            rule__Label__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Label__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__1"


    // $ANTLR start "rule__Label__Group__1__Impl"
    // InternalKubeArchitect.g:730:1: rule__Label__Group__1__Impl : ( ( rule__Label__KeyAssignment_1 ) ) ;
    public final void rule__Label__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:734:1: ( ( ( rule__Label__KeyAssignment_1 ) ) )
            // InternalKubeArchitect.g:735:1: ( ( rule__Label__KeyAssignment_1 ) )
            {
            // InternalKubeArchitect.g:735:1: ( ( rule__Label__KeyAssignment_1 ) )
            // InternalKubeArchitect.g:736:2: ( rule__Label__KeyAssignment_1 )
            {
             before(grammarAccess.getLabelAccess().getKeyAssignment_1()); 
            // InternalKubeArchitect.g:737:2: ( rule__Label__KeyAssignment_1 )
            // InternalKubeArchitect.g:737:3: rule__Label__KeyAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Label__KeyAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getLabelAccess().getKeyAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__1__Impl"


    // $ANTLR start "rule__Label__Group__2"
    // InternalKubeArchitect.g:745:1: rule__Label__Group__2 : rule__Label__Group__2__Impl rule__Label__Group__3 ;
    public final void rule__Label__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:749:1: ( rule__Label__Group__2__Impl rule__Label__Group__3 )
            // InternalKubeArchitect.g:750:2: rule__Label__Group__2__Impl rule__Label__Group__3
            {
            pushFollow(FOLLOW_11);
            rule__Label__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Label__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__2"


    // $ANTLR start "rule__Label__Group__2__Impl"
    // InternalKubeArchitect.g:757:1: rule__Label__Group__2__Impl : ( '=' ) ;
    public final void rule__Label__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:761:1: ( ( '=' ) )
            // InternalKubeArchitect.g:762:1: ( '=' )
            {
            // InternalKubeArchitect.g:762:1: ( '=' )
            // InternalKubeArchitect.g:763:2: '='
            {
             before(grammarAccess.getLabelAccess().getEqualsSignKeyword_2()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getEqualsSignKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__2__Impl"


    // $ANTLR start "rule__Label__Group__3"
    // InternalKubeArchitect.g:772:1: rule__Label__Group__3 : rule__Label__Group__3__Impl ;
    public final void rule__Label__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:776:1: ( rule__Label__Group__3__Impl )
            // InternalKubeArchitect.g:777:2: rule__Label__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Label__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__3"


    // $ANTLR start "rule__Label__Group__3__Impl"
    // InternalKubeArchitect.g:783:1: rule__Label__Group__3__Impl : ( ( rule__Label__ValueAssignment_3 ) ) ;
    public final void rule__Label__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:787:1: ( ( ( rule__Label__ValueAssignment_3 ) ) )
            // InternalKubeArchitect.g:788:1: ( ( rule__Label__ValueAssignment_3 ) )
            {
            // InternalKubeArchitect.g:788:1: ( ( rule__Label__ValueAssignment_3 ) )
            // InternalKubeArchitect.g:789:2: ( rule__Label__ValueAssignment_3 )
            {
             before(grammarAccess.getLabelAccess().getValueAssignment_3()); 
            // InternalKubeArchitect.g:790:2: ( rule__Label__ValueAssignment_3 )
            // InternalKubeArchitect.g:790:3: rule__Label__ValueAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Label__ValueAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getLabelAccess().getValueAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__3__Impl"


    // $ANTLR start "rule__Deployment__Group__0"
    // InternalKubeArchitect.g:799:1: rule__Deployment__Group__0 : rule__Deployment__Group__0__Impl rule__Deployment__Group__1 ;
    public final void rule__Deployment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:803:1: ( rule__Deployment__Group__0__Impl rule__Deployment__Group__1 )
            // InternalKubeArchitect.g:804:2: rule__Deployment__Group__0__Impl rule__Deployment__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Deployment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__0"


    // $ANTLR start "rule__Deployment__Group__0__Impl"
    // InternalKubeArchitect.g:811:1: rule__Deployment__Group__0__Impl : ( 'deployment' ) ;
    public final void rule__Deployment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:815:1: ( ( 'deployment' ) )
            // InternalKubeArchitect.g:816:1: ( 'deployment' )
            {
            // InternalKubeArchitect.g:816:1: ( 'deployment' )
            // InternalKubeArchitect.g:817:2: 'deployment'
            {
             before(grammarAccess.getDeploymentAccess().getDeploymentKeyword_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getDeploymentKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__0__Impl"


    // $ANTLR start "rule__Deployment__Group__1"
    // InternalKubeArchitect.g:826:1: rule__Deployment__Group__1 : rule__Deployment__Group__1__Impl rule__Deployment__Group__2 ;
    public final void rule__Deployment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:830:1: ( rule__Deployment__Group__1__Impl rule__Deployment__Group__2 )
            // InternalKubeArchitect.g:831:2: rule__Deployment__Group__1__Impl rule__Deployment__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__Deployment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__1"


    // $ANTLR start "rule__Deployment__Group__1__Impl"
    // InternalKubeArchitect.g:838:1: rule__Deployment__Group__1__Impl : ( ( rule__Deployment__NameAssignment_1 ) ) ;
    public final void rule__Deployment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:842:1: ( ( ( rule__Deployment__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:843:1: ( ( rule__Deployment__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:843:1: ( ( rule__Deployment__NameAssignment_1 ) )
            // InternalKubeArchitect.g:844:2: ( rule__Deployment__NameAssignment_1 )
            {
             before(grammarAccess.getDeploymentAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:845:2: ( rule__Deployment__NameAssignment_1 )
            // InternalKubeArchitect.g:845:3: rule__Deployment__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getDeploymentAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__1__Impl"


    // $ANTLR start "rule__Deployment__Group__2"
    // InternalKubeArchitect.g:853:1: rule__Deployment__Group__2 : rule__Deployment__Group__2__Impl rule__Deployment__Group__3 ;
    public final void rule__Deployment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:857:1: ( rule__Deployment__Group__2__Impl rule__Deployment__Group__3 )
            // InternalKubeArchitect.g:858:2: rule__Deployment__Group__2__Impl rule__Deployment__Group__3
            {
            pushFollow(FOLLOW_12);
            rule__Deployment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__2"


    // $ANTLR start "rule__Deployment__Group__2__Impl"
    // InternalKubeArchitect.g:865:1: rule__Deployment__Group__2__Impl : ( '{' ) ;
    public final void rule__Deployment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:869:1: ( ( '{' ) )
            // InternalKubeArchitect.g:870:1: ( '{' )
            {
            // InternalKubeArchitect.g:870:1: ( '{' )
            // InternalKubeArchitect.g:871:2: '{'
            {
             before(grammarAccess.getDeploymentAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__2__Impl"


    // $ANTLR start "rule__Deployment__Group__3"
    // InternalKubeArchitect.g:880:1: rule__Deployment__Group__3 : rule__Deployment__Group__3__Impl rule__Deployment__Group__4 ;
    public final void rule__Deployment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:884:1: ( rule__Deployment__Group__3__Impl rule__Deployment__Group__4 )
            // InternalKubeArchitect.g:885:2: rule__Deployment__Group__3__Impl rule__Deployment__Group__4
            {
            pushFollow(FOLLOW_12);
            rule__Deployment__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__3"


    // $ANTLR start "rule__Deployment__Group__3__Impl"
    // InternalKubeArchitect.g:892:1: rule__Deployment__Group__3__Impl : ( ( rule__Deployment__Group_3__0 )? ) ;
    public final void rule__Deployment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:896:1: ( ( ( rule__Deployment__Group_3__0 )? ) )
            // InternalKubeArchitect.g:897:1: ( ( rule__Deployment__Group_3__0 )? )
            {
            // InternalKubeArchitect.g:897:1: ( ( rule__Deployment__Group_3__0 )? )
            // InternalKubeArchitect.g:898:2: ( rule__Deployment__Group_3__0 )?
            {
             before(grammarAccess.getDeploymentAccess().getGroup_3()); 
            // InternalKubeArchitect.g:899:2: ( rule__Deployment__Group_3__0 )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==21) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalKubeArchitect.g:899:3: rule__Deployment__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Deployment__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDeploymentAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__3__Impl"


    // $ANTLR start "rule__Deployment__Group__4"
    // InternalKubeArchitect.g:907:1: rule__Deployment__Group__4 : rule__Deployment__Group__4__Impl rule__Deployment__Group__5 ;
    public final void rule__Deployment__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:911:1: ( rule__Deployment__Group__4__Impl rule__Deployment__Group__5 )
            // InternalKubeArchitect.g:912:2: rule__Deployment__Group__4__Impl rule__Deployment__Group__5
            {
            pushFollow(FOLLOW_12);
            rule__Deployment__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__4"


    // $ANTLR start "rule__Deployment__Group__4__Impl"
    // InternalKubeArchitect.g:919:1: rule__Deployment__Group__4__Impl : ( ( rule__Deployment__Group_4__0 )? ) ;
    public final void rule__Deployment__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:923:1: ( ( ( rule__Deployment__Group_4__0 )? ) )
            // InternalKubeArchitect.g:924:1: ( ( rule__Deployment__Group_4__0 )? )
            {
            // InternalKubeArchitect.g:924:1: ( ( rule__Deployment__Group_4__0 )? )
            // InternalKubeArchitect.g:925:2: ( rule__Deployment__Group_4__0 )?
            {
             before(grammarAccess.getDeploymentAccess().getGroup_4()); 
            // InternalKubeArchitect.g:926:2: ( rule__Deployment__Group_4__0 )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==22) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalKubeArchitect.g:926:3: rule__Deployment__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Deployment__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDeploymentAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__4__Impl"


    // $ANTLR start "rule__Deployment__Group__5"
    // InternalKubeArchitect.g:934:1: rule__Deployment__Group__5 : rule__Deployment__Group__5__Impl rule__Deployment__Group__6 ;
    public final void rule__Deployment__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:938:1: ( rule__Deployment__Group__5__Impl rule__Deployment__Group__6 )
            // InternalKubeArchitect.g:939:2: rule__Deployment__Group__5__Impl rule__Deployment__Group__6
            {
            pushFollow(FOLLOW_13);
            rule__Deployment__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__5"


    // $ANTLR start "rule__Deployment__Group__5__Impl"
    // InternalKubeArchitect.g:946:1: rule__Deployment__Group__5__Impl : ( ( ( rule__Deployment__ContainersAssignment_5 ) ) ( ( rule__Deployment__ContainersAssignment_5 )* ) ) ;
    public final void rule__Deployment__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:950:1: ( ( ( ( rule__Deployment__ContainersAssignment_5 ) ) ( ( rule__Deployment__ContainersAssignment_5 )* ) ) )
            // InternalKubeArchitect.g:951:1: ( ( ( rule__Deployment__ContainersAssignment_5 ) ) ( ( rule__Deployment__ContainersAssignment_5 )* ) )
            {
            // InternalKubeArchitect.g:951:1: ( ( ( rule__Deployment__ContainersAssignment_5 ) ) ( ( rule__Deployment__ContainersAssignment_5 )* ) )
            // InternalKubeArchitect.g:952:2: ( ( rule__Deployment__ContainersAssignment_5 ) ) ( ( rule__Deployment__ContainersAssignment_5 )* )
            {
            // InternalKubeArchitect.g:952:2: ( ( rule__Deployment__ContainersAssignment_5 ) )
            // InternalKubeArchitect.g:953:3: ( rule__Deployment__ContainersAssignment_5 )
            {
             before(grammarAccess.getDeploymentAccess().getContainersAssignment_5()); 
            // InternalKubeArchitect.g:954:3: ( rule__Deployment__ContainersAssignment_5 )
            // InternalKubeArchitect.g:954:4: rule__Deployment__ContainersAssignment_5
            {
            pushFollow(FOLLOW_14);
            rule__Deployment__ContainersAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getDeploymentAccess().getContainersAssignment_5()); 

            }

            // InternalKubeArchitect.g:957:2: ( ( rule__Deployment__ContainersAssignment_5 )* )
            // InternalKubeArchitect.g:958:3: ( rule__Deployment__ContainersAssignment_5 )*
            {
             before(grammarAccess.getDeploymentAccess().getContainersAssignment_5()); 
            // InternalKubeArchitect.g:959:3: ( rule__Deployment__ContainersAssignment_5 )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==25) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalKubeArchitect.g:959:4: rule__Deployment__ContainersAssignment_5
            	    {
            	    pushFollow(FOLLOW_14);
            	    rule__Deployment__ContainersAssignment_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

             after(grammarAccess.getDeploymentAccess().getContainersAssignment_5()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__5__Impl"


    // $ANTLR start "rule__Deployment__Group__6"
    // InternalKubeArchitect.g:968:1: rule__Deployment__Group__6 : rule__Deployment__Group__6__Impl rule__Deployment__Group__7 ;
    public final void rule__Deployment__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:972:1: ( rule__Deployment__Group__6__Impl rule__Deployment__Group__7 )
            // InternalKubeArchitect.g:973:2: rule__Deployment__Group__6__Impl rule__Deployment__Group__7
            {
            pushFollow(FOLLOW_13);
            rule__Deployment__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__6"


    // $ANTLR start "rule__Deployment__Group__6__Impl"
    // InternalKubeArchitect.g:980:1: rule__Deployment__Group__6__Impl : ( ( rule__Deployment__ServiceAssignment_6 )? ) ;
    public final void rule__Deployment__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:984:1: ( ( ( rule__Deployment__ServiceAssignment_6 )? ) )
            // InternalKubeArchitect.g:985:1: ( ( rule__Deployment__ServiceAssignment_6 )? )
            {
            // InternalKubeArchitect.g:985:1: ( ( rule__Deployment__ServiceAssignment_6 )? )
            // InternalKubeArchitect.g:986:2: ( rule__Deployment__ServiceAssignment_6 )?
            {
             before(grammarAccess.getDeploymentAccess().getServiceAssignment_6()); 
            // InternalKubeArchitect.g:987:2: ( rule__Deployment__ServiceAssignment_6 )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==27) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalKubeArchitect.g:987:3: rule__Deployment__ServiceAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__Deployment__ServiceAssignment_6();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDeploymentAccess().getServiceAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__6__Impl"


    // $ANTLR start "rule__Deployment__Group__7"
    // InternalKubeArchitect.g:995:1: rule__Deployment__Group__7 : rule__Deployment__Group__7__Impl rule__Deployment__Group__8 ;
    public final void rule__Deployment__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:999:1: ( rule__Deployment__Group__7__Impl rule__Deployment__Group__8 )
            // InternalKubeArchitect.g:1000:2: rule__Deployment__Group__7__Impl rule__Deployment__Group__8
            {
            pushFollow(FOLLOW_13);
            rule__Deployment__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__7"


    // $ANTLR start "rule__Deployment__Group__7__Impl"
    // InternalKubeArchitect.g:1007:1: rule__Deployment__Group__7__Impl : ( ( rule__Deployment__SecretRefsAssignment_7 )* ) ;
    public final void rule__Deployment__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1011:1: ( ( ( rule__Deployment__SecretRefsAssignment_7 )* ) )
            // InternalKubeArchitect.g:1012:1: ( ( rule__Deployment__SecretRefsAssignment_7 )* )
            {
            // InternalKubeArchitect.g:1012:1: ( ( rule__Deployment__SecretRefsAssignment_7 )* )
            // InternalKubeArchitect.g:1013:2: ( rule__Deployment__SecretRefsAssignment_7 )*
            {
             before(grammarAccess.getDeploymentAccess().getSecretRefsAssignment_7()); 
            // InternalKubeArchitect.g:1014:2: ( rule__Deployment__SecretRefsAssignment_7 )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==39) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalKubeArchitect.g:1014:3: rule__Deployment__SecretRefsAssignment_7
            	    {
            	    pushFollow(FOLLOW_15);
            	    rule__Deployment__SecretRefsAssignment_7();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

             after(grammarAccess.getDeploymentAccess().getSecretRefsAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__7__Impl"


    // $ANTLR start "rule__Deployment__Group__8"
    // InternalKubeArchitect.g:1022:1: rule__Deployment__Group__8 : rule__Deployment__Group__8__Impl rule__Deployment__Group__9 ;
    public final void rule__Deployment__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1026:1: ( rule__Deployment__Group__8__Impl rule__Deployment__Group__9 )
            // InternalKubeArchitect.g:1027:2: rule__Deployment__Group__8__Impl rule__Deployment__Group__9
            {
            pushFollow(FOLLOW_13);
            rule__Deployment__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__8"


    // $ANTLR start "rule__Deployment__Group__8__Impl"
    // InternalKubeArchitect.g:1034:1: rule__Deployment__Group__8__Impl : ( ( rule__Deployment__ConfigMapRefsAssignment_8 )* ) ;
    public final void rule__Deployment__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1038:1: ( ( ( rule__Deployment__ConfigMapRefsAssignment_8 )* ) )
            // InternalKubeArchitect.g:1039:1: ( ( rule__Deployment__ConfigMapRefsAssignment_8 )* )
            {
            // InternalKubeArchitect.g:1039:1: ( ( rule__Deployment__ConfigMapRefsAssignment_8 )* )
            // InternalKubeArchitect.g:1040:2: ( rule__Deployment__ConfigMapRefsAssignment_8 )*
            {
             before(grammarAccess.getDeploymentAccess().getConfigMapRefsAssignment_8()); 
            // InternalKubeArchitect.g:1041:2: ( rule__Deployment__ConfigMapRefsAssignment_8 )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==42) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalKubeArchitect.g:1041:3: rule__Deployment__ConfigMapRefsAssignment_8
            	    {
            	    pushFollow(FOLLOW_16);
            	    rule__Deployment__ConfigMapRefsAssignment_8();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

             after(grammarAccess.getDeploymentAccess().getConfigMapRefsAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__8__Impl"


    // $ANTLR start "rule__Deployment__Group__9"
    // InternalKubeArchitect.g:1049:1: rule__Deployment__Group__9 : rule__Deployment__Group__9__Impl ;
    public final void rule__Deployment__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1053:1: ( rule__Deployment__Group__9__Impl )
            // InternalKubeArchitect.g:1054:2: rule__Deployment__Group__9__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__Group__9__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__9"


    // $ANTLR start "rule__Deployment__Group__9__Impl"
    // InternalKubeArchitect.g:1060:1: rule__Deployment__Group__9__Impl : ( '}' ) ;
    public final void rule__Deployment__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1064:1: ( ( '}' ) )
            // InternalKubeArchitect.g:1065:1: ( '}' )
            {
            // InternalKubeArchitect.g:1065:1: ( '}' )
            // InternalKubeArchitect.g:1066:2: '}'
            {
             before(grammarAccess.getDeploymentAccess().getRightCurlyBracketKeyword_9()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getRightCurlyBracketKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group__9__Impl"


    // $ANTLR start "rule__Deployment__Group_3__0"
    // InternalKubeArchitect.g:1076:1: rule__Deployment__Group_3__0 : rule__Deployment__Group_3__0__Impl rule__Deployment__Group_3__1 ;
    public final void rule__Deployment__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1080:1: ( rule__Deployment__Group_3__0__Impl rule__Deployment__Group_3__1 )
            // InternalKubeArchitect.g:1081:2: rule__Deployment__Group_3__0__Impl rule__Deployment__Group_3__1
            {
            pushFollow(FOLLOW_11);
            rule__Deployment__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_3__0"


    // $ANTLR start "rule__Deployment__Group_3__0__Impl"
    // InternalKubeArchitect.g:1088:1: rule__Deployment__Group_3__0__Impl : ( 'image' ) ;
    public final void rule__Deployment__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1092:1: ( ( 'image' ) )
            // InternalKubeArchitect.g:1093:1: ( 'image' )
            {
            // InternalKubeArchitect.g:1093:1: ( 'image' )
            // InternalKubeArchitect.g:1094:2: 'image'
            {
             before(grammarAccess.getDeploymentAccess().getImageKeyword_3_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getImageKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_3__0__Impl"


    // $ANTLR start "rule__Deployment__Group_3__1"
    // InternalKubeArchitect.g:1103:1: rule__Deployment__Group_3__1 : rule__Deployment__Group_3__1__Impl ;
    public final void rule__Deployment__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1107:1: ( rule__Deployment__Group_3__1__Impl )
            // InternalKubeArchitect.g:1108:2: rule__Deployment__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_3__1"


    // $ANTLR start "rule__Deployment__Group_3__1__Impl"
    // InternalKubeArchitect.g:1114:1: rule__Deployment__Group_3__1__Impl : ( ( rule__Deployment__ImageAssignment_3_1 ) ) ;
    public final void rule__Deployment__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1118:1: ( ( ( rule__Deployment__ImageAssignment_3_1 ) ) )
            // InternalKubeArchitect.g:1119:1: ( ( rule__Deployment__ImageAssignment_3_1 ) )
            {
            // InternalKubeArchitect.g:1119:1: ( ( rule__Deployment__ImageAssignment_3_1 ) )
            // InternalKubeArchitect.g:1120:2: ( rule__Deployment__ImageAssignment_3_1 )
            {
             before(grammarAccess.getDeploymentAccess().getImageAssignment_3_1()); 
            // InternalKubeArchitect.g:1121:2: ( rule__Deployment__ImageAssignment_3_1 )
            // InternalKubeArchitect.g:1121:3: rule__Deployment__ImageAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__ImageAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getDeploymentAccess().getImageAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_3__1__Impl"


    // $ANTLR start "rule__Deployment__Group_4__0"
    // InternalKubeArchitect.g:1130:1: rule__Deployment__Group_4__0 : rule__Deployment__Group_4__0__Impl rule__Deployment__Group_4__1 ;
    public final void rule__Deployment__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1134:1: ( rule__Deployment__Group_4__0__Impl rule__Deployment__Group_4__1 )
            // InternalKubeArchitect.g:1135:2: rule__Deployment__Group_4__0__Impl rule__Deployment__Group_4__1
            {
            pushFollow(FOLLOW_17);
            rule__Deployment__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Deployment__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_4__0"


    // $ANTLR start "rule__Deployment__Group_4__0__Impl"
    // InternalKubeArchitect.g:1142:1: rule__Deployment__Group_4__0__Impl : ( 'replicas' ) ;
    public final void rule__Deployment__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1146:1: ( ( 'replicas' ) )
            // InternalKubeArchitect.g:1147:1: ( 'replicas' )
            {
            // InternalKubeArchitect.g:1147:1: ( 'replicas' )
            // InternalKubeArchitect.g:1148:2: 'replicas'
            {
             before(grammarAccess.getDeploymentAccess().getReplicasKeyword_4_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getReplicasKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_4__0__Impl"


    // $ANTLR start "rule__Deployment__Group_4__1"
    // InternalKubeArchitect.g:1157:1: rule__Deployment__Group_4__1 : rule__Deployment__Group_4__1__Impl ;
    public final void rule__Deployment__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1161:1: ( rule__Deployment__Group_4__1__Impl )
            // InternalKubeArchitect.g:1162:2: rule__Deployment__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_4__1"


    // $ANTLR start "rule__Deployment__Group_4__1__Impl"
    // InternalKubeArchitect.g:1168:1: rule__Deployment__Group_4__1__Impl : ( ( rule__Deployment__ReplicasAssignment_4_1 ) ) ;
    public final void rule__Deployment__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1172:1: ( ( ( rule__Deployment__ReplicasAssignment_4_1 ) ) )
            // InternalKubeArchitect.g:1173:1: ( ( rule__Deployment__ReplicasAssignment_4_1 ) )
            {
            // InternalKubeArchitect.g:1173:1: ( ( rule__Deployment__ReplicasAssignment_4_1 ) )
            // InternalKubeArchitect.g:1174:2: ( rule__Deployment__ReplicasAssignment_4_1 )
            {
             before(grammarAccess.getDeploymentAccess().getReplicasAssignment_4_1()); 
            // InternalKubeArchitect.g:1175:2: ( rule__Deployment__ReplicasAssignment_4_1 )
            // InternalKubeArchitect.g:1175:3: rule__Deployment__ReplicasAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Deployment__ReplicasAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getDeploymentAccess().getReplicasAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__Group_4__1__Impl"


    // $ANTLR start "rule__Stateful__Group__0"
    // InternalKubeArchitect.g:1184:1: rule__Stateful__Group__0 : rule__Stateful__Group__0__Impl rule__Stateful__Group__1 ;
    public final void rule__Stateful__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1188:1: ( rule__Stateful__Group__0__Impl rule__Stateful__Group__1 )
            // InternalKubeArchitect.g:1189:2: rule__Stateful__Group__0__Impl rule__Stateful__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Stateful__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__0"


    // $ANTLR start "rule__Stateful__Group__0__Impl"
    // InternalKubeArchitect.g:1196:1: rule__Stateful__Group__0__Impl : ( 'stateful' ) ;
    public final void rule__Stateful__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1200:1: ( ( 'stateful' ) )
            // InternalKubeArchitect.g:1201:1: ( 'stateful' )
            {
            // InternalKubeArchitect.g:1201:1: ( 'stateful' )
            // InternalKubeArchitect.g:1202:2: 'stateful'
            {
             before(grammarAccess.getStatefulAccess().getStatefulKeyword_0()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getStatefulKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__0__Impl"


    // $ANTLR start "rule__Stateful__Group__1"
    // InternalKubeArchitect.g:1211:1: rule__Stateful__Group__1 : rule__Stateful__Group__1__Impl rule__Stateful__Group__2 ;
    public final void rule__Stateful__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1215:1: ( rule__Stateful__Group__1__Impl rule__Stateful__Group__2 )
            // InternalKubeArchitect.g:1216:2: rule__Stateful__Group__1__Impl rule__Stateful__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__Stateful__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__1"


    // $ANTLR start "rule__Stateful__Group__1__Impl"
    // InternalKubeArchitect.g:1223:1: rule__Stateful__Group__1__Impl : ( ( rule__Stateful__NameAssignment_1 ) ) ;
    public final void rule__Stateful__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1227:1: ( ( ( rule__Stateful__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:1228:1: ( ( rule__Stateful__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:1228:1: ( ( rule__Stateful__NameAssignment_1 ) )
            // InternalKubeArchitect.g:1229:2: ( rule__Stateful__NameAssignment_1 )
            {
             before(grammarAccess.getStatefulAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:1230:2: ( rule__Stateful__NameAssignment_1 )
            // InternalKubeArchitect.g:1230:3: rule__Stateful__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Stateful__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getStatefulAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__1__Impl"


    // $ANTLR start "rule__Stateful__Group__2"
    // InternalKubeArchitect.g:1238:1: rule__Stateful__Group__2 : rule__Stateful__Group__2__Impl rule__Stateful__Group__3 ;
    public final void rule__Stateful__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1242:1: ( rule__Stateful__Group__2__Impl rule__Stateful__Group__3 )
            // InternalKubeArchitect.g:1243:2: rule__Stateful__Group__2__Impl rule__Stateful__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__Stateful__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__2"


    // $ANTLR start "rule__Stateful__Group__2__Impl"
    // InternalKubeArchitect.g:1250:1: rule__Stateful__Group__2__Impl : ( '{' ) ;
    public final void rule__Stateful__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1254:1: ( ( '{' ) )
            // InternalKubeArchitect.g:1255:1: ( '{' )
            {
            // InternalKubeArchitect.g:1255:1: ( '{' )
            // InternalKubeArchitect.g:1256:2: '{'
            {
             before(grammarAccess.getStatefulAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__2__Impl"


    // $ANTLR start "rule__Stateful__Group__3"
    // InternalKubeArchitect.g:1265:1: rule__Stateful__Group__3 : rule__Stateful__Group__3__Impl rule__Stateful__Group__4 ;
    public final void rule__Stateful__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1269:1: ( rule__Stateful__Group__3__Impl rule__Stateful__Group__4 )
            // InternalKubeArchitect.g:1270:2: rule__Stateful__Group__3__Impl rule__Stateful__Group__4
            {
            pushFollow(FOLLOW_11);
            rule__Stateful__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__3"


    // $ANTLR start "rule__Stateful__Group__3__Impl"
    // InternalKubeArchitect.g:1277:1: rule__Stateful__Group__3__Impl : ( 'image' ) ;
    public final void rule__Stateful__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1281:1: ( ( 'image' ) )
            // InternalKubeArchitect.g:1282:1: ( 'image' )
            {
            // InternalKubeArchitect.g:1282:1: ( 'image' )
            // InternalKubeArchitect.g:1283:2: 'image'
            {
             before(grammarAccess.getStatefulAccess().getImageKeyword_3()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getImageKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__3__Impl"


    // $ANTLR start "rule__Stateful__Group__4"
    // InternalKubeArchitect.g:1292:1: rule__Stateful__Group__4 : rule__Stateful__Group__4__Impl rule__Stateful__Group__5 ;
    public final void rule__Stateful__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1296:1: ( rule__Stateful__Group__4__Impl rule__Stateful__Group__5 )
            // InternalKubeArchitect.g:1297:2: rule__Stateful__Group__4__Impl rule__Stateful__Group__5
            {
            pushFollow(FOLLOW_19);
            rule__Stateful__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__4"


    // $ANTLR start "rule__Stateful__Group__4__Impl"
    // InternalKubeArchitect.g:1304:1: rule__Stateful__Group__4__Impl : ( ( rule__Stateful__ImageAssignment_4 ) ) ;
    public final void rule__Stateful__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1308:1: ( ( ( rule__Stateful__ImageAssignment_4 ) ) )
            // InternalKubeArchitect.g:1309:1: ( ( rule__Stateful__ImageAssignment_4 ) )
            {
            // InternalKubeArchitect.g:1309:1: ( ( rule__Stateful__ImageAssignment_4 ) )
            // InternalKubeArchitect.g:1310:2: ( rule__Stateful__ImageAssignment_4 )
            {
             before(grammarAccess.getStatefulAccess().getImageAssignment_4()); 
            // InternalKubeArchitect.g:1311:2: ( rule__Stateful__ImageAssignment_4 )
            // InternalKubeArchitect.g:1311:3: rule__Stateful__ImageAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Stateful__ImageAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getStatefulAccess().getImageAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__4__Impl"


    // $ANTLR start "rule__Stateful__Group__5"
    // InternalKubeArchitect.g:1319:1: rule__Stateful__Group__5 : rule__Stateful__Group__5__Impl rule__Stateful__Group__6 ;
    public final void rule__Stateful__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1323:1: ( rule__Stateful__Group__5__Impl rule__Stateful__Group__6 )
            // InternalKubeArchitect.g:1324:2: rule__Stateful__Group__5__Impl rule__Stateful__Group__6
            {
            pushFollow(FOLLOW_11);
            rule__Stateful__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__5"


    // $ANTLR start "rule__Stateful__Group__5__Impl"
    // InternalKubeArchitect.g:1331:1: rule__Stateful__Group__5__Impl : ( 'storage' ) ;
    public final void rule__Stateful__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1335:1: ( ( 'storage' ) )
            // InternalKubeArchitect.g:1336:1: ( 'storage' )
            {
            // InternalKubeArchitect.g:1336:1: ( 'storage' )
            // InternalKubeArchitect.g:1337:2: 'storage'
            {
             before(grammarAccess.getStatefulAccess().getStorageKeyword_5()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getStorageKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__5__Impl"


    // $ANTLR start "rule__Stateful__Group__6"
    // InternalKubeArchitect.g:1346:1: rule__Stateful__Group__6 : rule__Stateful__Group__6__Impl rule__Stateful__Group__7 ;
    public final void rule__Stateful__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1350:1: ( rule__Stateful__Group__6__Impl rule__Stateful__Group__7 )
            // InternalKubeArchitect.g:1351:2: rule__Stateful__Group__6__Impl rule__Stateful__Group__7
            {
            pushFollow(FOLLOW_20);
            rule__Stateful__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__6"


    // $ANTLR start "rule__Stateful__Group__6__Impl"
    // InternalKubeArchitect.g:1358:1: rule__Stateful__Group__6__Impl : ( ( rule__Stateful__StorageAssignment_6 ) ) ;
    public final void rule__Stateful__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1362:1: ( ( ( rule__Stateful__StorageAssignment_6 ) ) )
            // InternalKubeArchitect.g:1363:1: ( ( rule__Stateful__StorageAssignment_6 ) )
            {
            // InternalKubeArchitect.g:1363:1: ( ( rule__Stateful__StorageAssignment_6 ) )
            // InternalKubeArchitect.g:1364:2: ( rule__Stateful__StorageAssignment_6 )
            {
             before(grammarAccess.getStatefulAccess().getStorageAssignment_6()); 
            // InternalKubeArchitect.g:1365:2: ( rule__Stateful__StorageAssignment_6 )
            // InternalKubeArchitect.g:1365:3: rule__Stateful__StorageAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Stateful__StorageAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getStatefulAccess().getStorageAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__6__Impl"


    // $ANTLR start "rule__Stateful__Group__7"
    // InternalKubeArchitect.g:1373:1: rule__Stateful__Group__7 : rule__Stateful__Group__7__Impl rule__Stateful__Group__8 ;
    public final void rule__Stateful__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1377:1: ( rule__Stateful__Group__7__Impl rule__Stateful__Group__8 )
            // InternalKubeArchitect.g:1378:2: rule__Stateful__Group__7__Impl rule__Stateful__Group__8
            {
            pushFollow(FOLLOW_20);
            rule__Stateful__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Stateful__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__7"


    // $ANTLR start "rule__Stateful__Group__7__Impl"
    // InternalKubeArchitect.g:1385:1: rule__Stateful__Group__7__Impl : ( ( rule__Stateful__ServiceAssignment_7 )? ) ;
    public final void rule__Stateful__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1389:1: ( ( ( rule__Stateful__ServiceAssignment_7 )? ) )
            // InternalKubeArchitect.g:1390:1: ( ( rule__Stateful__ServiceAssignment_7 )? )
            {
            // InternalKubeArchitect.g:1390:1: ( ( rule__Stateful__ServiceAssignment_7 )? )
            // InternalKubeArchitect.g:1391:2: ( rule__Stateful__ServiceAssignment_7 )?
            {
             before(grammarAccess.getStatefulAccess().getServiceAssignment_7()); 
            // InternalKubeArchitect.g:1392:2: ( rule__Stateful__ServiceAssignment_7 )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==27) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalKubeArchitect.g:1392:3: rule__Stateful__ServiceAssignment_7
                    {
                    pushFollow(FOLLOW_2);
                    rule__Stateful__ServiceAssignment_7();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getStatefulAccess().getServiceAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__7__Impl"


    // $ANTLR start "rule__Stateful__Group__8"
    // InternalKubeArchitect.g:1400:1: rule__Stateful__Group__8 : rule__Stateful__Group__8__Impl ;
    public final void rule__Stateful__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1404:1: ( rule__Stateful__Group__8__Impl )
            // InternalKubeArchitect.g:1405:2: rule__Stateful__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Stateful__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__8"


    // $ANTLR start "rule__Stateful__Group__8__Impl"
    // InternalKubeArchitect.g:1411:1: rule__Stateful__Group__8__Impl : ( '}' ) ;
    public final void rule__Stateful__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1415:1: ( ( '}' ) )
            // InternalKubeArchitect.g:1416:1: ( '}' )
            {
            // InternalKubeArchitect.g:1416:1: ( '}' )
            // InternalKubeArchitect.g:1417:2: '}'
            {
             before(grammarAccess.getStatefulAccess().getRightCurlyBracketKeyword_8()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getRightCurlyBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__Group__8__Impl"


    // $ANTLR start "rule__Container__Group__0"
    // InternalKubeArchitect.g:1427:1: rule__Container__Group__0 : rule__Container__Group__0__Impl rule__Container__Group__1 ;
    public final void rule__Container__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1431:1: ( rule__Container__Group__0__Impl rule__Container__Group__1 )
            // InternalKubeArchitect.g:1432:2: rule__Container__Group__0__Impl rule__Container__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Container__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__0"


    // $ANTLR start "rule__Container__Group__0__Impl"
    // InternalKubeArchitect.g:1439:1: rule__Container__Group__0__Impl : ( 'container' ) ;
    public final void rule__Container__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1443:1: ( ( 'container' ) )
            // InternalKubeArchitect.g:1444:1: ( 'container' )
            {
            // InternalKubeArchitect.g:1444:1: ( 'container' )
            // InternalKubeArchitect.g:1445:2: 'container'
            {
             before(grammarAccess.getContainerAccess().getContainerKeyword_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getContainerKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__0__Impl"


    // $ANTLR start "rule__Container__Group__1"
    // InternalKubeArchitect.g:1454:1: rule__Container__Group__1 : rule__Container__Group__1__Impl rule__Container__Group__2 ;
    public final void rule__Container__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1458:1: ( rule__Container__Group__1__Impl rule__Container__Group__2 )
            // InternalKubeArchitect.g:1459:2: rule__Container__Group__1__Impl rule__Container__Group__2
            {
            pushFollow(FOLLOW_18);
            rule__Container__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__1"


    // $ANTLR start "rule__Container__Group__1__Impl"
    // InternalKubeArchitect.g:1466:1: rule__Container__Group__1__Impl : ( ( rule__Container__NameAssignment_1 ) ) ;
    public final void rule__Container__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1470:1: ( ( ( rule__Container__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:1471:1: ( ( rule__Container__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:1471:1: ( ( rule__Container__NameAssignment_1 ) )
            // InternalKubeArchitect.g:1472:2: ( rule__Container__NameAssignment_1 )
            {
             before(grammarAccess.getContainerAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:1473:2: ( rule__Container__NameAssignment_1 )
            // InternalKubeArchitect.g:1473:3: rule__Container__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Container__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getContainerAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__1__Impl"


    // $ANTLR start "rule__Container__Group__2"
    // InternalKubeArchitect.g:1481:1: rule__Container__Group__2 : rule__Container__Group__2__Impl rule__Container__Group__3 ;
    public final void rule__Container__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1485:1: ( rule__Container__Group__2__Impl rule__Container__Group__3 )
            // InternalKubeArchitect.g:1486:2: rule__Container__Group__2__Impl rule__Container__Group__3
            {
            pushFollow(FOLLOW_11);
            rule__Container__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__2"


    // $ANTLR start "rule__Container__Group__2__Impl"
    // InternalKubeArchitect.g:1493:1: rule__Container__Group__2__Impl : ( 'image' ) ;
    public final void rule__Container__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1497:1: ( ( 'image' ) )
            // InternalKubeArchitect.g:1498:1: ( 'image' )
            {
            // InternalKubeArchitect.g:1498:1: ( 'image' )
            // InternalKubeArchitect.g:1499:2: 'image'
            {
             before(grammarAccess.getContainerAccess().getImageKeyword_2()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getImageKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__2__Impl"


    // $ANTLR start "rule__Container__Group__3"
    // InternalKubeArchitect.g:1508:1: rule__Container__Group__3 : rule__Container__Group__3__Impl rule__Container__Group__4 ;
    public final void rule__Container__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1512:1: ( rule__Container__Group__3__Impl rule__Container__Group__4 )
            // InternalKubeArchitect.g:1513:2: rule__Container__Group__3__Impl rule__Container__Group__4
            {
            pushFollow(FOLLOW_21);
            rule__Container__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__3"


    // $ANTLR start "rule__Container__Group__3__Impl"
    // InternalKubeArchitect.g:1520:1: rule__Container__Group__3__Impl : ( ( rule__Container__ImageAssignment_3 ) ) ;
    public final void rule__Container__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1524:1: ( ( ( rule__Container__ImageAssignment_3 ) ) )
            // InternalKubeArchitect.g:1525:1: ( ( rule__Container__ImageAssignment_3 ) )
            {
            // InternalKubeArchitect.g:1525:1: ( ( rule__Container__ImageAssignment_3 ) )
            // InternalKubeArchitect.g:1526:2: ( rule__Container__ImageAssignment_3 )
            {
             before(grammarAccess.getContainerAccess().getImageAssignment_3()); 
            // InternalKubeArchitect.g:1527:2: ( rule__Container__ImageAssignment_3 )
            // InternalKubeArchitect.g:1527:3: rule__Container__ImageAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Container__ImageAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getContainerAccess().getImageAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__3__Impl"


    // $ANTLR start "rule__Container__Group__4"
    // InternalKubeArchitect.g:1535:1: rule__Container__Group__4 : rule__Container__Group__4__Impl rule__Container__Group__5 ;
    public final void rule__Container__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1539:1: ( rule__Container__Group__4__Impl rule__Container__Group__5 )
            // InternalKubeArchitect.g:1540:2: rule__Container__Group__4__Impl rule__Container__Group__5
            {
            pushFollow(FOLLOW_21);
            rule__Container__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__4"


    // $ANTLR start "rule__Container__Group__4__Impl"
    // InternalKubeArchitect.g:1547:1: rule__Container__Group__4__Impl : ( ( rule__Container__Group_4__0 )? ) ;
    public final void rule__Container__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1551:1: ( ( ( rule__Container__Group_4__0 )? ) )
            // InternalKubeArchitect.g:1552:1: ( ( rule__Container__Group_4__0 )? )
            {
            // InternalKubeArchitect.g:1552:1: ( ( rule__Container__Group_4__0 )? )
            // InternalKubeArchitect.g:1553:2: ( rule__Container__Group_4__0 )?
            {
             before(grammarAccess.getContainerAccess().getGroup_4()); 
            // InternalKubeArchitect.g:1554:2: ( rule__Container__Group_4__0 )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==26) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalKubeArchitect.g:1554:3: rule__Container__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Container__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getContainerAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__4__Impl"


    // $ANTLR start "rule__Container__Group__5"
    // InternalKubeArchitect.g:1562:1: rule__Container__Group__5 : rule__Container__Group__5__Impl ;
    public final void rule__Container__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1566:1: ( rule__Container__Group__5__Impl )
            // InternalKubeArchitect.g:1567:2: rule__Container__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Container__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__5"


    // $ANTLR start "rule__Container__Group__5__Impl"
    // InternalKubeArchitect.g:1573:1: rule__Container__Group__5__Impl : ( ( rule__Container__ResourcesAssignment_5 )? ) ;
    public final void rule__Container__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1577:1: ( ( ( rule__Container__ResourcesAssignment_5 )? ) )
            // InternalKubeArchitect.g:1578:1: ( ( rule__Container__ResourcesAssignment_5 )? )
            {
            // InternalKubeArchitect.g:1578:1: ( ( rule__Container__ResourcesAssignment_5 )? )
            // InternalKubeArchitect.g:1579:2: ( rule__Container__ResourcesAssignment_5 )?
            {
             before(grammarAccess.getContainerAccess().getResourcesAssignment_5()); 
            // InternalKubeArchitect.g:1580:2: ( rule__Container__ResourcesAssignment_5 )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==29) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalKubeArchitect.g:1580:3: rule__Container__ResourcesAssignment_5
                    {
                    pushFollow(FOLLOW_2);
                    rule__Container__ResourcesAssignment_5();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getContainerAccess().getResourcesAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group__5__Impl"


    // $ANTLR start "rule__Container__Group_4__0"
    // InternalKubeArchitect.g:1589:1: rule__Container__Group_4__0 : rule__Container__Group_4__0__Impl rule__Container__Group_4__1 ;
    public final void rule__Container__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1593:1: ( rule__Container__Group_4__0__Impl rule__Container__Group_4__1 )
            // InternalKubeArchitect.g:1594:2: rule__Container__Group_4__0__Impl rule__Container__Group_4__1
            {
            pushFollow(FOLLOW_17);
            rule__Container__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Container__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group_4__0"


    // $ANTLR start "rule__Container__Group_4__0__Impl"
    // InternalKubeArchitect.g:1601:1: rule__Container__Group_4__0__Impl : ( 'port' ) ;
    public final void rule__Container__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1605:1: ( ( 'port' ) )
            // InternalKubeArchitect.g:1606:1: ( 'port' )
            {
            // InternalKubeArchitect.g:1606:1: ( 'port' )
            // InternalKubeArchitect.g:1607:2: 'port'
            {
             before(grammarAccess.getContainerAccess().getPortKeyword_4_0()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getPortKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group_4__0__Impl"


    // $ANTLR start "rule__Container__Group_4__1"
    // InternalKubeArchitect.g:1616:1: rule__Container__Group_4__1 : rule__Container__Group_4__1__Impl ;
    public final void rule__Container__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1620:1: ( rule__Container__Group_4__1__Impl )
            // InternalKubeArchitect.g:1621:2: rule__Container__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Container__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group_4__1"


    // $ANTLR start "rule__Container__Group_4__1__Impl"
    // InternalKubeArchitect.g:1627:1: rule__Container__Group_4__1__Impl : ( ( rule__Container__PortAssignment_4_1 ) ) ;
    public final void rule__Container__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1631:1: ( ( ( rule__Container__PortAssignment_4_1 ) ) )
            // InternalKubeArchitect.g:1632:1: ( ( rule__Container__PortAssignment_4_1 ) )
            {
            // InternalKubeArchitect.g:1632:1: ( ( rule__Container__PortAssignment_4_1 ) )
            // InternalKubeArchitect.g:1633:2: ( rule__Container__PortAssignment_4_1 )
            {
             before(grammarAccess.getContainerAccess().getPortAssignment_4_1()); 
            // InternalKubeArchitect.g:1634:2: ( rule__Container__PortAssignment_4_1 )
            // InternalKubeArchitect.g:1634:3: rule__Container__PortAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Container__PortAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getContainerAccess().getPortAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__Group_4__1__Impl"


    // $ANTLR start "rule__Service__Group__0"
    // InternalKubeArchitect.g:1643:1: rule__Service__Group__0 : rule__Service__Group__0__Impl rule__Service__Group__1 ;
    public final void rule__Service__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1647:1: ( rule__Service__Group__0__Impl rule__Service__Group__1 )
            // InternalKubeArchitect.g:1648:2: rule__Service__Group__0__Impl rule__Service__Group__1
            {
            pushFollow(FOLLOW_22);
            rule__Service__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__0"


    // $ANTLR start "rule__Service__Group__0__Impl"
    // InternalKubeArchitect.g:1655:1: rule__Service__Group__0__Impl : ( 'service' ) ;
    public final void rule__Service__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1659:1: ( ( 'service' ) )
            // InternalKubeArchitect.g:1660:1: ( 'service' )
            {
            // InternalKubeArchitect.g:1660:1: ( 'service' )
            // InternalKubeArchitect.g:1661:2: 'service'
            {
             before(grammarAccess.getServiceAccess().getServiceKeyword_0()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getServiceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__0__Impl"


    // $ANTLR start "rule__Service__Group__1"
    // InternalKubeArchitect.g:1670:1: rule__Service__Group__1 : rule__Service__Group__1__Impl rule__Service__Group__2 ;
    public final void rule__Service__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1674:1: ( rule__Service__Group__1__Impl rule__Service__Group__2 )
            // InternalKubeArchitect.g:1675:2: rule__Service__Group__1__Impl rule__Service__Group__2
            {
            pushFollow(FOLLOW_23);
            rule__Service__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__1"


    // $ANTLR start "rule__Service__Group__1__Impl"
    // InternalKubeArchitect.g:1682:1: rule__Service__Group__1__Impl : ( 'type' ) ;
    public final void rule__Service__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1686:1: ( ( 'type' ) )
            // InternalKubeArchitect.g:1687:1: ( 'type' )
            {
            // InternalKubeArchitect.g:1687:1: ( 'type' )
            // InternalKubeArchitect.g:1688:2: 'type'
            {
             before(grammarAccess.getServiceAccess().getTypeKeyword_1()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getTypeKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__1__Impl"


    // $ANTLR start "rule__Service__Group__2"
    // InternalKubeArchitect.g:1697:1: rule__Service__Group__2 : rule__Service__Group__2__Impl rule__Service__Group__3 ;
    public final void rule__Service__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1701:1: ( rule__Service__Group__2__Impl rule__Service__Group__3 )
            // InternalKubeArchitect.g:1702:2: rule__Service__Group__2__Impl rule__Service__Group__3
            {
            pushFollow(FOLLOW_24);
            rule__Service__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__2"


    // $ANTLR start "rule__Service__Group__2__Impl"
    // InternalKubeArchitect.g:1709:1: rule__Service__Group__2__Impl : ( ( rule__Service__TypeAssignment_2 ) ) ;
    public final void rule__Service__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1713:1: ( ( ( rule__Service__TypeAssignment_2 ) ) )
            // InternalKubeArchitect.g:1714:1: ( ( rule__Service__TypeAssignment_2 ) )
            {
            // InternalKubeArchitect.g:1714:1: ( ( rule__Service__TypeAssignment_2 ) )
            // InternalKubeArchitect.g:1715:2: ( rule__Service__TypeAssignment_2 )
            {
             before(grammarAccess.getServiceAccess().getTypeAssignment_2()); 
            // InternalKubeArchitect.g:1716:2: ( rule__Service__TypeAssignment_2 )
            // InternalKubeArchitect.g:1716:3: rule__Service__TypeAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Service__TypeAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getTypeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__2__Impl"


    // $ANTLR start "rule__Service__Group__3"
    // InternalKubeArchitect.g:1724:1: rule__Service__Group__3 : rule__Service__Group__3__Impl ;
    public final void rule__Service__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1728:1: ( rule__Service__Group__3__Impl )
            // InternalKubeArchitect.g:1729:2: rule__Service__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__3"


    // $ANTLR start "rule__Service__Group__3__Impl"
    // InternalKubeArchitect.g:1735:1: rule__Service__Group__3__Impl : ( ( rule__Service__Group_3__0 )? ) ;
    public final void rule__Service__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1739:1: ( ( ( rule__Service__Group_3__0 )? ) )
            // InternalKubeArchitect.g:1740:1: ( ( rule__Service__Group_3__0 )? )
            {
            // InternalKubeArchitect.g:1740:1: ( ( rule__Service__Group_3__0 )? )
            // InternalKubeArchitect.g:1741:2: ( rule__Service__Group_3__0 )?
            {
             before(grammarAccess.getServiceAccess().getGroup_3()); 
            // InternalKubeArchitect.g:1742:2: ( rule__Service__Group_3__0 )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==26) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalKubeArchitect.g:1742:3: rule__Service__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Service__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getServiceAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group__3__Impl"


    // $ANTLR start "rule__Service__Group_3__0"
    // InternalKubeArchitect.g:1751:1: rule__Service__Group_3__0 : rule__Service__Group_3__0__Impl rule__Service__Group_3__1 ;
    public final void rule__Service__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1755:1: ( rule__Service__Group_3__0__Impl rule__Service__Group_3__1 )
            // InternalKubeArchitect.g:1756:2: rule__Service__Group_3__0__Impl rule__Service__Group_3__1
            {
            pushFollow(FOLLOW_17);
            rule__Service__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Service__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_3__0"


    // $ANTLR start "rule__Service__Group_3__0__Impl"
    // InternalKubeArchitect.g:1763:1: rule__Service__Group_3__0__Impl : ( 'port' ) ;
    public final void rule__Service__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1767:1: ( ( 'port' ) )
            // InternalKubeArchitect.g:1768:1: ( 'port' )
            {
            // InternalKubeArchitect.g:1768:1: ( 'port' )
            // InternalKubeArchitect.g:1769:2: 'port'
            {
             before(grammarAccess.getServiceAccess().getPortKeyword_3_0()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getPortKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_3__0__Impl"


    // $ANTLR start "rule__Service__Group_3__1"
    // InternalKubeArchitect.g:1778:1: rule__Service__Group_3__1 : rule__Service__Group_3__1__Impl ;
    public final void rule__Service__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1782:1: ( rule__Service__Group_3__1__Impl )
            // InternalKubeArchitect.g:1783:2: rule__Service__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Service__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_3__1"


    // $ANTLR start "rule__Service__Group_3__1__Impl"
    // InternalKubeArchitect.g:1789:1: rule__Service__Group_3__1__Impl : ( ( rule__Service__PortAssignment_3_1 ) ) ;
    public final void rule__Service__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1793:1: ( ( ( rule__Service__PortAssignment_3_1 ) ) )
            // InternalKubeArchitect.g:1794:1: ( ( rule__Service__PortAssignment_3_1 ) )
            {
            // InternalKubeArchitect.g:1794:1: ( ( rule__Service__PortAssignment_3_1 ) )
            // InternalKubeArchitect.g:1795:2: ( rule__Service__PortAssignment_3_1 )
            {
             before(grammarAccess.getServiceAccess().getPortAssignment_3_1()); 
            // InternalKubeArchitect.g:1796:2: ( rule__Service__PortAssignment_3_1 )
            // InternalKubeArchitect.g:1796:3: rule__Service__PortAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Service__PortAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getServiceAccess().getPortAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__Group_3__1__Impl"


    // $ANTLR start "rule__Resources__Group__0"
    // InternalKubeArchitect.g:1805:1: rule__Resources__Group__0 : rule__Resources__Group__0__Impl rule__Resources__Group__1 ;
    public final void rule__Resources__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1809:1: ( rule__Resources__Group__0__Impl rule__Resources__Group__1 )
            // InternalKubeArchitect.g:1810:2: rule__Resources__Group__0__Impl rule__Resources__Group__1
            {
            pushFollow(FOLLOW_5);
            rule__Resources__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__0"


    // $ANTLR start "rule__Resources__Group__0__Impl"
    // InternalKubeArchitect.g:1817:1: rule__Resources__Group__0__Impl : ( 'resources' ) ;
    public final void rule__Resources__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1821:1: ( ( 'resources' ) )
            // InternalKubeArchitect.g:1822:1: ( 'resources' )
            {
            // InternalKubeArchitect.g:1822:1: ( 'resources' )
            // InternalKubeArchitect.g:1823:2: 'resources'
            {
             before(grammarAccess.getResourcesAccess().getResourcesKeyword_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getResourcesKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__0__Impl"


    // $ANTLR start "rule__Resources__Group__1"
    // InternalKubeArchitect.g:1832:1: rule__Resources__Group__1 : rule__Resources__Group__1__Impl rule__Resources__Group__2 ;
    public final void rule__Resources__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1836:1: ( rule__Resources__Group__1__Impl rule__Resources__Group__2 )
            // InternalKubeArchitect.g:1837:2: rule__Resources__Group__1__Impl rule__Resources__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__Resources__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__1"


    // $ANTLR start "rule__Resources__Group__1__Impl"
    // InternalKubeArchitect.g:1844:1: rule__Resources__Group__1__Impl : ( '{' ) ;
    public final void rule__Resources__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1848:1: ( ( '{' ) )
            // InternalKubeArchitect.g:1849:1: ( '{' )
            {
            // InternalKubeArchitect.g:1849:1: ( '{' )
            // InternalKubeArchitect.g:1850:2: '{'
            {
             before(grammarAccess.getResourcesAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__1__Impl"


    // $ANTLR start "rule__Resources__Group__2"
    // InternalKubeArchitect.g:1859:1: rule__Resources__Group__2 : rule__Resources__Group__2__Impl rule__Resources__Group__3 ;
    public final void rule__Resources__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1863:1: ( rule__Resources__Group__2__Impl rule__Resources__Group__3 )
            // InternalKubeArchitect.g:1864:2: rule__Resources__Group__2__Impl rule__Resources__Group__3
            {
            pushFollow(FOLLOW_25);
            rule__Resources__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__2"


    // $ANTLR start "rule__Resources__Group__2__Impl"
    // InternalKubeArchitect.g:1871:1: rule__Resources__Group__2__Impl : ( ( rule__Resources__Group_2__0 )? ) ;
    public final void rule__Resources__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1875:1: ( ( ( rule__Resources__Group_2__0 )? ) )
            // InternalKubeArchitect.g:1876:1: ( ( rule__Resources__Group_2__0 )? )
            {
            // InternalKubeArchitect.g:1876:1: ( ( rule__Resources__Group_2__0 )? )
            // InternalKubeArchitect.g:1877:2: ( rule__Resources__Group_2__0 )?
            {
             before(grammarAccess.getResourcesAccess().getGroup_2()); 
            // InternalKubeArchitect.g:1878:2: ( rule__Resources__Group_2__0 )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==30) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalKubeArchitect.g:1878:3: rule__Resources__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Resources__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getResourcesAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__2__Impl"


    // $ANTLR start "rule__Resources__Group__3"
    // InternalKubeArchitect.g:1886:1: rule__Resources__Group__3 : rule__Resources__Group__3__Impl rule__Resources__Group__4 ;
    public final void rule__Resources__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1890:1: ( rule__Resources__Group__3__Impl rule__Resources__Group__4 )
            // InternalKubeArchitect.g:1891:2: rule__Resources__Group__3__Impl rule__Resources__Group__4
            {
            pushFollow(FOLLOW_25);
            rule__Resources__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__3"


    // $ANTLR start "rule__Resources__Group__3__Impl"
    // InternalKubeArchitect.g:1898:1: rule__Resources__Group__3__Impl : ( ( rule__Resources__Group_3__0 )? ) ;
    public final void rule__Resources__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1902:1: ( ( ( rule__Resources__Group_3__0 )? ) )
            // InternalKubeArchitect.g:1903:1: ( ( rule__Resources__Group_3__0 )? )
            {
            // InternalKubeArchitect.g:1903:1: ( ( rule__Resources__Group_3__0 )? )
            // InternalKubeArchitect.g:1904:2: ( rule__Resources__Group_3__0 )?
            {
             before(grammarAccess.getResourcesAccess().getGroup_3()); 
            // InternalKubeArchitect.g:1905:2: ( rule__Resources__Group_3__0 )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==31) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalKubeArchitect.g:1905:3: rule__Resources__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Resources__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getResourcesAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__3__Impl"


    // $ANTLR start "rule__Resources__Group__4"
    // InternalKubeArchitect.g:1913:1: rule__Resources__Group__4 : rule__Resources__Group__4__Impl ;
    public final void rule__Resources__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1917:1: ( rule__Resources__Group__4__Impl )
            // InternalKubeArchitect.g:1918:2: rule__Resources__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Resources__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__4"


    // $ANTLR start "rule__Resources__Group__4__Impl"
    // InternalKubeArchitect.g:1924:1: rule__Resources__Group__4__Impl : ( '}' ) ;
    public final void rule__Resources__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1928:1: ( ( '}' ) )
            // InternalKubeArchitect.g:1929:1: ( '}' )
            {
            // InternalKubeArchitect.g:1929:1: ( '}' )
            // InternalKubeArchitect.g:1930:2: '}'
            {
             before(grammarAccess.getResourcesAccess().getRightCurlyBracketKeyword_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group__4__Impl"


    // $ANTLR start "rule__Resources__Group_2__0"
    // InternalKubeArchitect.g:1940:1: rule__Resources__Group_2__0 : rule__Resources__Group_2__0__Impl rule__Resources__Group_2__1 ;
    public final void rule__Resources__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1944:1: ( rule__Resources__Group_2__0__Impl rule__Resources__Group_2__1 )
            // InternalKubeArchitect.g:1945:2: rule__Resources__Group_2__0__Impl rule__Resources__Group_2__1
            {
            pushFollow(FOLLOW_11);
            rule__Resources__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_2__0"


    // $ANTLR start "rule__Resources__Group_2__0__Impl"
    // InternalKubeArchitect.g:1952:1: rule__Resources__Group_2__0__Impl : ( 'cpu' ) ;
    public final void rule__Resources__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1956:1: ( ( 'cpu' ) )
            // InternalKubeArchitect.g:1957:1: ( 'cpu' )
            {
            // InternalKubeArchitect.g:1957:1: ( 'cpu' )
            // InternalKubeArchitect.g:1958:2: 'cpu'
            {
             before(grammarAccess.getResourcesAccess().getCpuKeyword_2_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getCpuKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_2__0__Impl"


    // $ANTLR start "rule__Resources__Group_2__1"
    // InternalKubeArchitect.g:1967:1: rule__Resources__Group_2__1 : rule__Resources__Group_2__1__Impl ;
    public final void rule__Resources__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1971:1: ( rule__Resources__Group_2__1__Impl )
            // InternalKubeArchitect.g:1972:2: rule__Resources__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Resources__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_2__1"


    // $ANTLR start "rule__Resources__Group_2__1__Impl"
    // InternalKubeArchitect.g:1978:1: rule__Resources__Group_2__1__Impl : ( ( rule__Resources__CpuAssignment_2_1 ) ) ;
    public final void rule__Resources__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1982:1: ( ( ( rule__Resources__CpuAssignment_2_1 ) ) )
            // InternalKubeArchitect.g:1983:1: ( ( rule__Resources__CpuAssignment_2_1 ) )
            {
            // InternalKubeArchitect.g:1983:1: ( ( rule__Resources__CpuAssignment_2_1 ) )
            // InternalKubeArchitect.g:1984:2: ( rule__Resources__CpuAssignment_2_1 )
            {
             before(grammarAccess.getResourcesAccess().getCpuAssignment_2_1()); 
            // InternalKubeArchitect.g:1985:2: ( rule__Resources__CpuAssignment_2_1 )
            // InternalKubeArchitect.g:1985:3: rule__Resources__CpuAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__Resources__CpuAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getResourcesAccess().getCpuAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_2__1__Impl"


    // $ANTLR start "rule__Resources__Group_3__0"
    // InternalKubeArchitect.g:1994:1: rule__Resources__Group_3__0 : rule__Resources__Group_3__0__Impl rule__Resources__Group_3__1 ;
    public final void rule__Resources__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:1998:1: ( rule__Resources__Group_3__0__Impl rule__Resources__Group_3__1 )
            // InternalKubeArchitect.g:1999:2: rule__Resources__Group_3__0__Impl rule__Resources__Group_3__1
            {
            pushFollow(FOLLOW_11);
            rule__Resources__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Resources__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_3__0"


    // $ANTLR start "rule__Resources__Group_3__0__Impl"
    // InternalKubeArchitect.g:2006:1: rule__Resources__Group_3__0__Impl : ( 'mem' ) ;
    public final void rule__Resources__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2010:1: ( ( 'mem' ) )
            // InternalKubeArchitect.g:2011:1: ( 'mem' )
            {
            // InternalKubeArchitect.g:2011:1: ( 'mem' )
            // InternalKubeArchitect.g:2012:2: 'mem'
            {
             before(grammarAccess.getResourcesAccess().getMemKeyword_3_0()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getMemKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_3__0__Impl"


    // $ANTLR start "rule__Resources__Group_3__1"
    // InternalKubeArchitect.g:2021:1: rule__Resources__Group_3__1 : rule__Resources__Group_3__1__Impl ;
    public final void rule__Resources__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2025:1: ( rule__Resources__Group_3__1__Impl )
            // InternalKubeArchitect.g:2026:2: rule__Resources__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Resources__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_3__1"


    // $ANTLR start "rule__Resources__Group_3__1__Impl"
    // InternalKubeArchitect.g:2032:1: rule__Resources__Group_3__1__Impl : ( ( rule__Resources__MemAssignment_3_1 ) ) ;
    public final void rule__Resources__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2036:1: ( ( ( rule__Resources__MemAssignment_3_1 ) ) )
            // InternalKubeArchitect.g:2037:1: ( ( rule__Resources__MemAssignment_3_1 ) )
            {
            // InternalKubeArchitect.g:2037:1: ( ( rule__Resources__MemAssignment_3_1 ) )
            // InternalKubeArchitect.g:2038:2: ( rule__Resources__MemAssignment_3_1 )
            {
             before(grammarAccess.getResourcesAccess().getMemAssignment_3_1()); 
            // InternalKubeArchitect.g:2039:2: ( rule__Resources__MemAssignment_3_1 )
            // InternalKubeArchitect.g:2039:3: rule__Resources__MemAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Resources__MemAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getResourcesAccess().getMemAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__Group_3__1__Impl"


    // $ANTLR start "rule__Autoscaler__Group__0"
    // InternalKubeArchitect.g:2048:1: rule__Autoscaler__Group__0 : rule__Autoscaler__Group__0__Impl rule__Autoscaler__Group__1 ;
    public final void rule__Autoscaler__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2052:1: ( rule__Autoscaler__Group__0__Impl rule__Autoscaler__Group__1 )
            // InternalKubeArchitect.g:2053:2: rule__Autoscaler__Group__0__Impl rule__Autoscaler__Group__1
            {
            pushFollow(FOLLOW_26);
            rule__Autoscaler__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__0"


    // $ANTLR start "rule__Autoscaler__Group__0__Impl"
    // InternalKubeArchitect.g:2060:1: rule__Autoscaler__Group__0__Impl : ( 'hpa' ) ;
    public final void rule__Autoscaler__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2064:1: ( ( 'hpa' ) )
            // InternalKubeArchitect.g:2065:1: ( 'hpa' )
            {
            // InternalKubeArchitect.g:2065:1: ( 'hpa' )
            // InternalKubeArchitect.g:2066:2: 'hpa'
            {
             before(grammarAccess.getAutoscalerAccess().getHpaKeyword_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getHpaKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__0__Impl"


    // $ANTLR start "rule__Autoscaler__Group__1"
    // InternalKubeArchitect.g:2075:1: rule__Autoscaler__Group__1 : rule__Autoscaler__Group__1__Impl rule__Autoscaler__Group__2 ;
    public final void rule__Autoscaler__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2079:1: ( rule__Autoscaler__Group__1__Impl rule__Autoscaler__Group__2 )
            // InternalKubeArchitect.g:2080:2: rule__Autoscaler__Group__1__Impl rule__Autoscaler__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__Autoscaler__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__1"


    // $ANTLR start "rule__Autoscaler__Group__1__Impl"
    // InternalKubeArchitect.g:2087:1: rule__Autoscaler__Group__1__Impl : ( 'min' ) ;
    public final void rule__Autoscaler__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2091:1: ( ( 'min' ) )
            // InternalKubeArchitect.g:2092:1: ( 'min' )
            {
            // InternalKubeArchitect.g:2092:1: ( 'min' )
            // InternalKubeArchitect.g:2093:2: 'min'
            {
             before(grammarAccess.getAutoscalerAccess().getMinKeyword_1()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getMinKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__1__Impl"


    // $ANTLR start "rule__Autoscaler__Group__2"
    // InternalKubeArchitect.g:2102:1: rule__Autoscaler__Group__2 : rule__Autoscaler__Group__2__Impl rule__Autoscaler__Group__3 ;
    public final void rule__Autoscaler__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2106:1: ( rule__Autoscaler__Group__2__Impl rule__Autoscaler__Group__3 )
            // InternalKubeArchitect.g:2107:2: rule__Autoscaler__Group__2__Impl rule__Autoscaler__Group__3
            {
            pushFollow(FOLLOW_27);
            rule__Autoscaler__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__2"


    // $ANTLR start "rule__Autoscaler__Group__2__Impl"
    // InternalKubeArchitect.g:2114:1: rule__Autoscaler__Group__2__Impl : ( ( rule__Autoscaler__MinAssignment_2 ) ) ;
    public final void rule__Autoscaler__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2118:1: ( ( ( rule__Autoscaler__MinAssignment_2 ) ) )
            // InternalKubeArchitect.g:2119:1: ( ( rule__Autoscaler__MinAssignment_2 ) )
            {
            // InternalKubeArchitect.g:2119:1: ( ( rule__Autoscaler__MinAssignment_2 ) )
            // InternalKubeArchitect.g:2120:2: ( rule__Autoscaler__MinAssignment_2 )
            {
             before(grammarAccess.getAutoscalerAccess().getMinAssignment_2()); 
            // InternalKubeArchitect.g:2121:2: ( rule__Autoscaler__MinAssignment_2 )
            // InternalKubeArchitect.g:2121:3: rule__Autoscaler__MinAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Autoscaler__MinAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getAutoscalerAccess().getMinAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__2__Impl"


    // $ANTLR start "rule__Autoscaler__Group__3"
    // InternalKubeArchitect.g:2129:1: rule__Autoscaler__Group__3 : rule__Autoscaler__Group__3__Impl rule__Autoscaler__Group__4 ;
    public final void rule__Autoscaler__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2133:1: ( rule__Autoscaler__Group__3__Impl rule__Autoscaler__Group__4 )
            // InternalKubeArchitect.g:2134:2: rule__Autoscaler__Group__3__Impl rule__Autoscaler__Group__4
            {
            pushFollow(FOLLOW_17);
            rule__Autoscaler__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__3"


    // $ANTLR start "rule__Autoscaler__Group__3__Impl"
    // InternalKubeArchitect.g:2141:1: rule__Autoscaler__Group__3__Impl : ( 'max' ) ;
    public final void rule__Autoscaler__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2145:1: ( ( 'max' ) )
            // InternalKubeArchitect.g:2146:1: ( 'max' )
            {
            // InternalKubeArchitect.g:2146:1: ( 'max' )
            // InternalKubeArchitect.g:2147:2: 'max'
            {
             before(grammarAccess.getAutoscalerAccess().getMaxKeyword_3()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getMaxKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__3__Impl"


    // $ANTLR start "rule__Autoscaler__Group__4"
    // InternalKubeArchitect.g:2156:1: rule__Autoscaler__Group__4 : rule__Autoscaler__Group__4__Impl rule__Autoscaler__Group__5 ;
    public final void rule__Autoscaler__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2160:1: ( rule__Autoscaler__Group__4__Impl rule__Autoscaler__Group__5 )
            // InternalKubeArchitect.g:2161:2: rule__Autoscaler__Group__4__Impl rule__Autoscaler__Group__5
            {
            pushFollow(FOLLOW_28);
            rule__Autoscaler__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__4"


    // $ANTLR start "rule__Autoscaler__Group__4__Impl"
    // InternalKubeArchitect.g:2168:1: rule__Autoscaler__Group__4__Impl : ( ( rule__Autoscaler__MaxAssignment_4 ) ) ;
    public final void rule__Autoscaler__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2172:1: ( ( ( rule__Autoscaler__MaxAssignment_4 ) ) )
            // InternalKubeArchitect.g:2173:1: ( ( rule__Autoscaler__MaxAssignment_4 ) )
            {
            // InternalKubeArchitect.g:2173:1: ( ( rule__Autoscaler__MaxAssignment_4 ) )
            // InternalKubeArchitect.g:2174:2: ( rule__Autoscaler__MaxAssignment_4 )
            {
             before(grammarAccess.getAutoscalerAccess().getMaxAssignment_4()); 
            // InternalKubeArchitect.g:2175:2: ( rule__Autoscaler__MaxAssignment_4 )
            // InternalKubeArchitect.g:2175:3: rule__Autoscaler__MaxAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Autoscaler__MaxAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getAutoscalerAccess().getMaxAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__4__Impl"


    // $ANTLR start "rule__Autoscaler__Group__5"
    // InternalKubeArchitect.g:2183:1: rule__Autoscaler__Group__5 : rule__Autoscaler__Group__5__Impl rule__Autoscaler__Group__6 ;
    public final void rule__Autoscaler__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2187:1: ( rule__Autoscaler__Group__5__Impl rule__Autoscaler__Group__6 )
            // InternalKubeArchitect.g:2188:2: rule__Autoscaler__Group__5__Impl rule__Autoscaler__Group__6
            {
            pushFollow(FOLLOW_17);
            rule__Autoscaler__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__5"


    // $ANTLR start "rule__Autoscaler__Group__5__Impl"
    // InternalKubeArchitect.g:2195:1: rule__Autoscaler__Group__5__Impl : ( 'cpuPercent' ) ;
    public final void rule__Autoscaler__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2199:1: ( ( 'cpuPercent' ) )
            // InternalKubeArchitect.g:2200:1: ( 'cpuPercent' )
            {
            // InternalKubeArchitect.g:2200:1: ( 'cpuPercent' )
            // InternalKubeArchitect.g:2201:2: 'cpuPercent'
            {
             before(grammarAccess.getAutoscalerAccess().getCpuPercentKeyword_5()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getCpuPercentKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__5__Impl"


    // $ANTLR start "rule__Autoscaler__Group__6"
    // InternalKubeArchitect.g:2210:1: rule__Autoscaler__Group__6 : rule__Autoscaler__Group__6__Impl ;
    public final void rule__Autoscaler__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2214:1: ( rule__Autoscaler__Group__6__Impl )
            // InternalKubeArchitect.g:2215:2: rule__Autoscaler__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Autoscaler__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__6"


    // $ANTLR start "rule__Autoscaler__Group__6__Impl"
    // InternalKubeArchitect.g:2221:1: rule__Autoscaler__Group__6__Impl : ( ( rule__Autoscaler__CpuPercentAssignment_6 ) ) ;
    public final void rule__Autoscaler__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2225:1: ( ( ( rule__Autoscaler__CpuPercentAssignment_6 ) ) )
            // InternalKubeArchitect.g:2226:1: ( ( rule__Autoscaler__CpuPercentAssignment_6 ) )
            {
            // InternalKubeArchitect.g:2226:1: ( ( rule__Autoscaler__CpuPercentAssignment_6 ) )
            // InternalKubeArchitect.g:2227:2: ( rule__Autoscaler__CpuPercentAssignment_6 )
            {
             before(grammarAccess.getAutoscalerAccess().getCpuPercentAssignment_6()); 
            // InternalKubeArchitect.g:2228:2: ( rule__Autoscaler__CpuPercentAssignment_6 )
            // InternalKubeArchitect.g:2228:3: rule__Autoscaler__CpuPercentAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Autoscaler__CpuPercentAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getAutoscalerAccess().getCpuPercentAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__Group__6__Impl"


    // $ANTLR start "rule__Ingress__Group__0"
    // InternalKubeArchitect.g:2237:1: rule__Ingress__Group__0 : rule__Ingress__Group__0__Impl rule__Ingress__Group__1 ;
    public final void rule__Ingress__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2241:1: ( rule__Ingress__Group__0__Impl rule__Ingress__Group__1 )
            // InternalKubeArchitect.g:2242:2: rule__Ingress__Group__0__Impl rule__Ingress__Group__1
            {
            pushFollow(FOLLOW_29);
            rule__Ingress__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ingress__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__0"


    // $ANTLR start "rule__Ingress__Group__0__Impl"
    // InternalKubeArchitect.g:2249:1: rule__Ingress__Group__0__Impl : ( 'ingress' ) ;
    public final void rule__Ingress__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2253:1: ( ( 'ingress' ) )
            // InternalKubeArchitect.g:2254:1: ( 'ingress' )
            {
            // InternalKubeArchitect.g:2254:1: ( 'ingress' )
            // InternalKubeArchitect.g:2255:2: 'ingress'
            {
             before(grammarAccess.getIngressAccess().getIngressKeyword_0()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getIngressAccess().getIngressKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__0__Impl"


    // $ANTLR start "rule__Ingress__Group__1"
    // InternalKubeArchitect.g:2264:1: rule__Ingress__Group__1 : rule__Ingress__Group__1__Impl rule__Ingress__Group__2 ;
    public final void rule__Ingress__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2268:1: ( rule__Ingress__Group__1__Impl rule__Ingress__Group__2 )
            // InternalKubeArchitect.g:2269:2: rule__Ingress__Group__1__Impl rule__Ingress__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__Ingress__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ingress__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__1"


    // $ANTLR start "rule__Ingress__Group__1__Impl"
    // InternalKubeArchitect.g:2276:1: rule__Ingress__Group__1__Impl : ( 'host' ) ;
    public final void rule__Ingress__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2280:1: ( ( 'host' ) )
            // InternalKubeArchitect.g:2281:1: ( 'host' )
            {
            // InternalKubeArchitect.g:2281:1: ( 'host' )
            // InternalKubeArchitect.g:2282:2: 'host'
            {
             before(grammarAccess.getIngressAccess().getHostKeyword_1()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getIngressAccess().getHostKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__1__Impl"


    // $ANTLR start "rule__Ingress__Group__2"
    // InternalKubeArchitect.g:2291:1: rule__Ingress__Group__2 : rule__Ingress__Group__2__Impl rule__Ingress__Group__3 ;
    public final void rule__Ingress__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2295:1: ( rule__Ingress__Group__2__Impl rule__Ingress__Group__3 )
            // InternalKubeArchitect.g:2296:2: rule__Ingress__Group__2__Impl rule__Ingress__Group__3
            {
            pushFollow(FOLLOW_30);
            rule__Ingress__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ingress__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__2"


    // $ANTLR start "rule__Ingress__Group__2__Impl"
    // InternalKubeArchitect.g:2303:1: rule__Ingress__Group__2__Impl : ( ( rule__Ingress__HostAssignment_2 ) ) ;
    public final void rule__Ingress__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2307:1: ( ( ( rule__Ingress__HostAssignment_2 ) ) )
            // InternalKubeArchitect.g:2308:1: ( ( rule__Ingress__HostAssignment_2 ) )
            {
            // InternalKubeArchitect.g:2308:1: ( ( rule__Ingress__HostAssignment_2 ) )
            // InternalKubeArchitect.g:2309:2: ( rule__Ingress__HostAssignment_2 )
            {
             before(grammarAccess.getIngressAccess().getHostAssignment_2()); 
            // InternalKubeArchitect.g:2310:2: ( rule__Ingress__HostAssignment_2 )
            // InternalKubeArchitect.g:2310:3: rule__Ingress__HostAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Ingress__HostAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getIngressAccess().getHostAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__2__Impl"


    // $ANTLR start "rule__Ingress__Group__3"
    // InternalKubeArchitect.g:2318:1: rule__Ingress__Group__3 : rule__Ingress__Group__3__Impl ;
    public final void rule__Ingress__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2322:1: ( rule__Ingress__Group__3__Impl )
            // InternalKubeArchitect.g:2323:2: rule__Ingress__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Ingress__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__3"


    // $ANTLR start "rule__Ingress__Group__3__Impl"
    // InternalKubeArchitect.g:2329:1: rule__Ingress__Group__3__Impl : ( ( rule__Ingress__Group_3__0 )? ) ;
    public final void rule__Ingress__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2333:1: ( ( ( rule__Ingress__Group_3__0 )? ) )
            // InternalKubeArchitect.g:2334:1: ( ( rule__Ingress__Group_3__0 )? )
            {
            // InternalKubeArchitect.g:2334:1: ( ( rule__Ingress__Group_3__0 )? )
            // InternalKubeArchitect.g:2335:2: ( rule__Ingress__Group_3__0 )?
            {
             before(grammarAccess.getIngressAccess().getGroup_3()); 
            // InternalKubeArchitect.g:2336:2: ( rule__Ingress__Group_3__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==38) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalKubeArchitect.g:2336:3: rule__Ingress__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Ingress__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getIngressAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group__3__Impl"


    // $ANTLR start "rule__Ingress__Group_3__0"
    // InternalKubeArchitect.g:2345:1: rule__Ingress__Group_3__0 : rule__Ingress__Group_3__0__Impl rule__Ingress__Group_3__1 ;
    public final void rule__Ingress__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2349:1: ( rule__Ingress__Group_3__0__Impl rule__Ingress__Group_3__1 )
            // InternalKubeArchitect.g:2350:2: rule__Ingress__Group_3__0__Impl rule__Ingress__Group_3__1
            {
            pushFollow(FOLLOW_31);
            rule__Ingress__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Ingress__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group_3__0"


    // $ANTLR start "rule__Ingress__Group_3__0__Impl"
    // InternalKubeArchitect.g:2357:1: rule__Ingress__Group_3__0__Impl : ( 'tls' ) ;
    public final void rule__Ingress__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2361:1: ( ( 'tls' ) )
            // InternalKubeArchitect.g:2362:1: ( 'tls' )
            {
            // InternalKubeArchitect.g:2362:1: ( 'tls' )
            // InternalKubeArchitect.g:2363:2: 'tls'
            {
             before(grammarAccess.getIngressAccess().getTlsKeyword_3_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getIngressAccess().getTlsKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group_3__0__Impl"


    // $ANTLR start "rule__Ingress__Group_3__1"
    // InternalKubeArchitect.g:2372:1: rule__Ingress__Group_3__1 : rule__Ingress__Group_3__1__Impl ;
    public final void rule__Ingress__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2376:1: ( rule__Ingress__Group_3__1__Impl )
            // InternalKubeArchitect.g:2377:2: rule__Ingress__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Ingress__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group_3__1"


    // $ANTLR start "rule__Ingress__Group_3__1__Impl"
    // InternalKubeArchitect.g:2383:1: rule__Ingress__Group_3__1__Impl : ( ( rule__Ingress__TlsAssignment_3_1 ) ) ;
    public final void rule__Ingress__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2387:1: ( ( ( rule__Ingress__TlsAssignment_3_1 ) ) )
            // InternalKubeArchitect.g:2388:1: ( ( rule__Ingress__TlsAssignment_3_1 ) )
            {
            // InternalKubeArchitect.g:2388:1: ( ( rule__Ingress__TlsAssignment_3_1 ) )
            // InternalKubeArchitect.g:2389:2: ( rule__Ingress__TlsAssignment_3_1 )
            {
             before(grammarAccess.getIngressAccess().getTlsAssignment_3_1()); 
            // InternalKubeArchitect.g:2390:2: ( rule__Ingress__TlsAssignment_3_1 )
            // InternalKubeArchitect.g:2390:3: rule__Ingress__TlsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Ingress__TlsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getIngressAccess().getTlsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__Group_3__1__Impl"


    // $ANTLR start "rule__SecretRef__Group__0"
    // InternalKubeArchitect.g:2399:1: rule__SecretRef__Group__0 : rule__SecretRef__Group__0__Impl rule__SecretRef__Group__1 ;
    public final void rule__SecretRef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2403:1: ( rule__SecretRef__Group__0__Impl rule__SecretRef__Group__1 )
            // InternalKubeArchitect.g:2404:2: rule__SecretRef__Group__0__Impl rule__SecretRef__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__SecretRef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__0"


    // $ANTLR start "rule__SecretRef__Group__0__Impl"
    // InternalKubeArchitect.g:2411:1: rule__SecretRef__Group__0__Impl : ( 'secretRef' ) ;
    public final void rule__SecretRef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2415:1: ( ( 'secretRef' ) )
            // InternalKubeArchitect.g:2416:1: ( 'secretRef' )
            {
            // InternalKubeArchitect.g:2416:1: ( 'secretRef' )
            // InternalKubeArchitect.g:2417:2: 'secretRef'
            {
             before(grammarAccess.getSecretRefAccess().getSecretRefKeyword_0()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getSecretRefKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__0__Impl"


    // $ANTLR start "rule__SecretRef__Group__1"
    // InternalKubeArchitect.g:2426:1: rule__SecretRef__Group__1 : rule__SecretRef__Group__1__Impl rule__SecretRef__Group__2 ;
    public final void rule__SecretRef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2430:1: ( rule__SecretRef__Group__1__Impl rule__SecretRef__Group__2 )
            // InternalKubeArchitect.g:2431:2: rule__SecretRef__Group__1__Impl rule__SecretRef__Group__2
            {
            pushFollow(FOLLOW_32);
            rule__SecretRef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__1"


    // $ANTLR start "rule__SecretRef__Group__1__Impl"
    // InternalKubeArchitect.g:2438:1: rule__SecretRef__Group__1__Impl : ( ( rule__SecretRef__NameAssignment_1 ) ) ;
    public final void rule__SecretRef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2442:1: ( ( ( rule__SecretRef__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:2443:1: ( ( rule__SecretRef__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:2443:1: ( ( rule__SecretRef__NameAssignment_1 ) )
            // InternalKubeArchitect.g:2444:2: ( rule__SecretRef__NameAssignment_1 )
            {
             before(grammarAccess.getSecretRefAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:2445:2: ( rule__SecretRef__NameAssignment_1 )
            // InternalKubeArchitect.g:2445:3: rule__SecretRef__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__SecretRef__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSecretRefAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__1__Impl"


    // $ANTLR start "rule__SecretRef__Group__2"
    // InternalKubeArchitect.g:2453:1: rule__SecretRef__Group__2 : rule__SecretRef__Group__2__Impl rule__SecretRef__Group__3 ;
    public final void rule__SecretRef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2457:1: ( rule__SecretRef__Group__2__Impl rule__SecretRef__Group__3 )
            // InternalKubeArchitect.g:2458:2: rule__SecretRef__Group__2__Impl rule__SecretRef__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__SecretRef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__2"


    // $ANTLR start "rule__SecretRef__Group__2__Impl"
    // InternalKubeArchitect.g:2465:1: rule__SecretRef__Group__2__Impl : ( 'secretName:' ) ;
    public final void rule__SecretRef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2469:1: ( ( 'secretName:' ) )
            // InternalKubeArchitect.g:2470:1: ( 'secretName:' )
            {
            // InternalKubeArchitect.g:2470:1: ( 'secretName:' )
            // InternalKubeArchitect.g:2471:2: 'secretName:'
            {
             before(grammarAccess.getSecretRefAccess().getSecretNameKeyword_2()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getSecretNameKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__2__Impl"


    // $ANTLR start "rule__SecretRef__Group__3"
    // InternalKubeArchitect.g:2480:1: rule__SecretRef__Group__3 : rule__SecretRef__Group__3__Impl rule__SecretRef__Group__4 ;
    public final void rule__SecretRef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2484:1: ( rule__SecretRef__Group__3__Impl rule__SecretRef__Group__4 )
            // InternalKubeArchitect.g:2485:2: rule__SecretRef__Group__3__Impl rule__SecretRef__Group__4
            {
            pushFollow(FOLLOW_33);
            rule__SecretRef__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__3"


    // $ANTLR start "rule__SecretRef__Group__3__Impl"
    // InternalKubeArchitect.g:2492:1: rule__SecretRef__Group__3__Impl : ( ( rule__SecretRef__SecretNameAssignment_3 ) ) ;
    public final void rule__SecretRef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2496:1: ( ( ( rule__SecretRef__SecretNameAssignment_3 ) ) )
            // InternalKubeArchitect.g:2497:1: ( ( rule__SecretRef__SecretNameAssignment_3 ) )
            {
            // InternalKubeArchitect.g:2497:1: ( ( rule__SecretRef__SecretNameAssignment_3 ) )
            // InternalKubeArchitect.g:2498:2: ( rule__SecretRef__SecretNameAssignment_3 )
            {
             before(grammarAccess.getSecretRefAccess().getSecretNameAssignment_3()); 
            // InternalKubeArchitect.g:2499:2: ( rule__SecretRef__SecretNameAssignment_3 )
            // InternalKubeArchitect.g:2499:3: rule__SecretRef__SecretNameAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__SecretRef__SecretNameAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSecretRefAccess().getSecretNameAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__3__Impl"


    // $ANTLR start "rule__SecretRef__Group__4"
    // InternalKubeArchitect.g:2507:1: rule__SecretRef__Group__4 : rule__SecretRef__Group__4__Impl rule__SecretRef__Group__5 ;
    public final void rule__SecretRef__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2511:1: ( rule__SecretRef__Group__4__Impl rule__SecretRef__Group__5 )
            // InternalKubeArchitect.g:2512:2: rule__SecretRef__Group__4__Impl rule__SecretRef__Group__5
            {
            pushFollow(FOLLOW_4);
            rule__SecretRef__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__4"


    // $ANTLR start "rule__SecretRef__Group__4__Impl"
    // InternalKubeArchitect.g:2519:1: rule__SecretRef__Group__4__Impl : ( 'key:' ) ;
    public final void rule__SecretRef__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2523:1: ( ( 'key:' ) )
            // InternalKubeArchitect.g:2524:1: ( 'key:' )
            {
            // InternalKubeArchitect.g:2524:1: ( 'key:' )
            // InternalKubeArchitect.g:2525:2: 'key:'
            {
             before(grammarAccess.getSecretRefAccess().getKeyKeyword_4()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getKeyKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__4__Impl"


    // $ANTLR start "rule__SecretRef__Group__5"
    // InternalKubeArchitect.g:2534:1: rule__SecretRef__Group__5 : rule__SecretRef__Group__5__Impl ;
    public final void rule__SecretRef__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2538:1: ( rule__SecretRef__Group__5__Impl )
            // InternalKubeArchitect.g:2539:2: rule__SecretRef__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SecretRef__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__5"


    // $ANTLR start "rule__SecretRef__Group__5__Impl"
    // InternalKubeArchitect.g:2545:1: rule__SecretRef__Group__5__Impl : ( ( rule__SecretRef__KeyAssignment_5 ) ) ;
    public final void rule__SecretRef__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2549:1: ( ( ( rule__SecretRef__KeyAssignment_5 ) ) )
            // InternalKubeArchitect.g:2550:1: ( ( rule__SecretRef__KeyAssignment_5 ) )
            {
            // InternalKubeArchitect.g:2550:1: ( ( rule__SecretRef__KeyAssignment_5 ) )
            // InternalKubeArchitect.g:2551:2: ( rule__SecretRef__KeyAssignment_5 )
            {
             before(grammarAccess.getSecretRefAccess().getKeyAssignment_5()); 
            // InternalKubeArchitect.g:2552:2: ( rule__SecretRef__KeyAssignment_5 )
            // InternalKubeArchitect.g:2552:3: rule__SecretRef__KeyAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__SecretRef__KeyAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSecretRefAccess().getKeyAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__Group__5__Impl"


    // $ANTLR start "rule__ConfigMapRef__Group__0"
    // InternalKubeArchitect.g:2561:1: rule__ConfigMapRef__Group__0 : rule__ConfigMapRef__Group__0__Impl rule__ConfigMapRef__Group__1 ;
    public final void rule__ConfigMapRef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2565:1: ( rule__ConfigMapRef__Group__0__Impl rule__ConfigMapRef__Group__1 )
            // InternalKubeArchitect.g:2566:2: rule__ConfigMapRef__Group__0__Impl rule__ConfigMapRef__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__ConfigMapRef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__0"


    // $ANTLR start "rule__ConfigMapRef__Group__0__Impl"
    // InternalKubeArchitect.g:2573:1: rule__ConfigMapRef__Group__0__Impl : ( 'configMapRef' ) ;
    public final void rule__ConfigMapRef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2577:1: ( ( 'configMapRef' ) )
            // InternalKubeArchitect.g:2578:1: ( 'configMapRef' )
            {
            // InternalKubeArchitect.g:2578:1: ( 'configMapRef' )
            // InternalKubeArchitect.g:2579:2: 'configMapRef'
            {
             before(grammarAccess.getConfigMapRefAccess().getConfigMapRefKeyword_0()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getConfigMapRefAccess().getConfigMapRefKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__0__Impl"


    // $ANTLR start "rule__ConfigMapRef__Group__1"
    // InternalKubeArchitect.g:2588:1: rule__ConfigMapRef__Group__1 : rule__ConfigMapRef__Group__1__Impl rule__ConfigMapRef__Group__2 ;
    public final void rule__ConfigMapRef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2592:1: ( rule__ConfigMapRef__Group__1__Impl rule__ConfigMapRef__Group__2 )
            // InternalKubeArchitect.g:2593:2: rule__ConfigMapRef__Group__1__Impl rule__ConfigMapRef__Group__2
            {
            pushFollow(FOLLOW_34);
            rule__ConfigMapRef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__1"


    // $ANTLR start "rule__ConfigMapRef__Group__1__Impl"
    // InternalKubeArchitect.g:2600:1: rule__ConfigMapRef__Group__1__Impl : ( ( rule__ConfigMapRef__NameAssignment_1 ) ) ;
    public final void rule__ConfigMapRef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2604:1: ( ( ( rule__ConfigMapRef__NameAssignment_1 ) ) )
            // InternalKubeArchitect.g:2605:1: ( ( rule__ConfigMapRef__NameAssignment_1 ) )
            {
            // InternalKubeArchitect.g:2605:1: ( ( rule__ConfigMapRef__NameAssignment_1 ) )
            // InternalKubeArchitect.g:2606:2: ( rule__ConfigMapRef__NameAssignment_1 )
            {
             before(grammarAccess.getConfigMapRefAccess().getNameAssignment_1()); 
            // InternalKubeArchitect.g:2607:2: ( rule__ConfigMapRef__NameAssignment_1 )
            // InternalKubeArchitect.g:2607:3: rule__ConfigMapRef__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConfigMapRefAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__1__Impl"


    // $ANTLR start "rule__ConfigMapRef__Group__2"
    // InternalKubeArchitect.g:2615:1: rule__ConfigMapRef__Group__2 : rule__ConfigMapRef__Group__2__Impl rule__ConfigMapRef__Group__3 ;
    public final void rule__ConfigMapRef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2619:1: ( rule__ConfigMapRef__Group__2__Impl rule__ConfigMapRef__Group__3 )
            // InternalKubeArchitect.g:2620:2: rule__ConfigMapRef__Group__2__Impl rule__ConfigMapRef__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__ConfigMapRef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__2"


    // $ANTLR start "rule__ConfigMapRef__Group__2__Impl"
    // InternalKubeArchitect.g:2627:1: rule__ConfigMapRef__Group__2__Impl : ( 'configName:' ) ;
    public final void rule__ConfigMapRef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2631:1: ( ( 'configName:' ) )
            // InternalKubeArchitect.g:2632:1: ( 'configName:' )
            {
            // InternalKubeArchitect.g:2632:1: ( 'configName:' )
            // InternalKubeArchitect.g:2633:2: 'configName:'
            {
             before(grammarAccess.getConfigMapRefAccess().getConfigNameKeyword_2()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getConfigMapRefAccess().getConfigNameKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__2__Impl"


    // $ANTLR start "rule__ConfigMapRef__Group__3"
    // InternalKubeArchitect.g:2642:1: rule__ConfigMapRef__Group__3 : rule__ConfigMapRef__Group__3__Impl ;
    public final void rule__ConfigMapRef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2646:1: ( rule__ConfigMapRef__Group__3__Impl )
            // InternalKubeArchitect.g:2647:2: rule__ConfigMapRef__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__3"


    // $ANTLR start "rule__ConfigMapRef__Group__3__Impl"
    // InternalKubeArchitect.g:2653:1: rule__ConfigMapRef__Group__3__Impl : ( ( rule__ConfigMapRef__ConfigNameAssignment_3 ) ) ;
    public final void rule__ConfigMapRef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2657:1: ( ( ( rule__ConfigMapRef__ConfigNameAssignment_3 ) ) )
            // InternalKubeArchitect.g:2658:1: ( ( rule__ConfigMapRef__ConfigNameAssignment_3 ) )
            {
            // InternalKubeArchitect.g:2658:1: ( ( rule__ConfigMapRef__ConfigNameAssignment_3 ) )
            // InternalKubeArchitect.g:2659:2: ( rule__ConfigMapRef__ConfigNameAssignment_3 )
            {
             before(grammarAccess.getConfigMapRefAccess().getConfigNameAssignment_3()); 
            // InternalKubeArchitect.g:2660:2: ( rule__ConfigMapRef__ConfigNameAssignment_3 )
            // InternalKubeArchitect.g:2660:3: rule__ConfigMapRef__ConfigNameAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ConfigMapRef__ConfigNameAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getConfigMapRefAccess().getConfigNameAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__Group__3__Impl"


    // $ANTLR start "rule__Model__AppsAssignment"
    // InternalKubeArchitect.g:2669:1: rule__Model__AppsAssignment : ( ruleApp ) ;
    public final void rule__Model__AppsAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2673:1: ( ( ruleApp ) )
            // InternalKubeArchitect.g:2674:2: ( ruleApp )
            {
            // InternalKubeArchitect.g:2674:2: ( ruleApp )
            // InternalKubeArchitect.g:2675:3: ruleApp
            {
             before(grammarAccess.getModelAccess().getAppsAppParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleApp();

            state._fsp--;

             after(grammarAccess.getModelAccess().getAppsAppParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Model__AppsAssignment"


    // $ANTLR start "rule__App__NameAssignment_1"
    // InternalKubeArchitect.g:2684:1: rule__App__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__App__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2688:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:2689:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:2689:2: ( RULE_ID )
            // InternalKubeArchitect.g:2690:3: RULE_ID
            {
             before(grammarAccess.getAppAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAppAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__NameAssignment_1"


    // $ANTLR start "rule__App__NamespaceAssignment_3"
    // InternalKubeArchitect.g:2699:1: rule__App__NamespaceAssignment_3 : ( RULE_STRING ) ;
    public final void rule__App__NamespaceAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2703:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2704:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2704:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2705:3: RULE_STRING
            {
             before(grammarAccess.getAppAccess().getNamespaceSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAppAccess().getNamespaceSTRINGTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__NamespaceAssignment_3"


    // $ANTLR start "rule__App__LabelsAssignment_4"
    // InternalKubeArchitect.g:2714:1: rule__App__LabelsAssignment_4 : ( ruleLabel ) ;
    public final void rule__App__LabelsAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2718:1: ( ( ruleLabel ) )
            // InternalKubeArchitect.g:2719:2: ( ruleLabel )
            {
            // InternalKubeArchitect.g:2719:2: ( ruleLabel )
            // InternalKubeArchitect.g:2720:3: ruleLabel
            {
             before(grammarAccess.getAppAccess().getLabelsLabelParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleLabel();

            state._fsp--;

             after(grammarAccess.getAppAccess().getLabelsLabelParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__LabelsAssignment_4"


    // $ANTLR start "rule__App__ComponentsAssignment_5"
    // InternalKubeArchitect.g:2729:1: rule__App__ComponentsAssignment_5 : ( ruleComponent ) ;
    public final void rule__App__ComponentsAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2733:1: ( ( ruleComponent ) )
            // InternalKubeArchitect.g:2734:2: ( ruleComponent )
            {
            // InternalKubeArchitect.g:2734:2: ( ruleComponent )
            // InternalKubeArchitect.g:2735:3: ruleComponent
            {
             before(grammarAccess.getAppAccess().getComponentsComponentParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleComponent();

            state._fsp--;

             after(grammarAccess.getAppAccess().getComponentsComponentParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__ComponentsAssignment_5"


    // $ANTLR start "rule__App__IngressAssignment_6"
    // InternalKubeArchitect.g:2744:1: rule__App__IngressAssignment_6 : ( ruleIngress ) ;
    public final void rule__App__IngressAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2748:1: ( ( ruleIngress ) )
            // InternalKubeArchitect.g:2749:2: ( ruleIngress )
            {
            // InternalKubeArchitect.g:2749:2: ( ruleIngress )
            // InternalKubeArchitect.g:2750:3: ruleIngress
            {
             before(grammarAccess.getAppAccess().getIngressIngressParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleIngress();

            state._fsp--;

             after(grammarAccess.getAppAccess().getIngressIngressParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__IngressAssignment_6"


    // $ANTLR start "rule__App__AutoscalerAssignment_7"
    // InternalKubeArchitect.g:2759:1: rule__App__AutoscalerAssignment_7 : ( ruleAutoscaler ) ;
    public final void rule__App__AutoscalerAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2763:1: ( ( ruleAutoscaler ) )
            // InternalKubeArchitect.g:2764:2: ( ruleAutoscaler )
            {
            // InternalKubeArchitect.g:2764:2: ( ruleAutoscaler )
            // InternalKubeArchitect.g:2765:3: ruleAutoscaler
            {
             before(grammarAccess.getAppAccess().getAutoscalerAutoscalerParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleAutoscaler();

            state._fsp--;

             after(grammarAccess.getAppAccess().getAutoscalerAutoscalerParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__App__AutoscalerAssignment_7"


    // $ANTLR start "rule__Label__KeyAssignment_1"
    // InternalKubeArchitect.g:2774:1: rule__Label__KeyAssignment_1 : ( RULE_ID ) ;
    public final void rule__Label__KeyAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2778:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:2779:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:2779:2: ( RULE_ID )
            // InternalKubeArchitect.g:2780:3: RULE_ID
            {
             before(grammarAccess.getLabelAccess().getKeyIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getKeyIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__KeyAssignment_1"


    // $ANTLR start "rule__Label__ValueAssignment_3"
    // InternalKubeArchitect.g:2789:1: rule__Label__ValueAssignment_3 : ( RULE_STRING ) ;
    public final void rule__Label__ValueAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2793:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2794:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2794:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2795:3: RULE_STRING
            {
             before(grammarAccess.getLabelAccess().getValueSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getValueSTRINGTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__ValueAssignment_3"


    // $ANTLR start "rule__Deployment__NameAssignment_1"
    // InternalKubeArchitect.g:2804:1: rule__Deployment__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Deployment__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2808:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:2809:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:2809:2: ( RULE_ID )
            // InternalKubeArchitect.g:2810:3: RULE_ID
            {
             before(grammarAccess.getDeploymentAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__NameAssignment_1"


    // $ANTLR start "rule__Deployment__ImageAssignment_3_1"
    // InternalKubeArchitect.g:2819:1: rule__Deployment__ImageAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__Deployment__ImageAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2823:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2824:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2824:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2825:3: RULE_STRING
            {
             before(grammarAccess.getDeploymentAccess().getImageSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getImageSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__ImageAssignment_3_1"


    // $ANTLR start "rule__Deployment__ReplicasAssignment_4_1"
    // InternalKubeArchitect.g:2834:1: rule__Deployment__ReplicasAssignment_4_1 : ( RULE_INT ) ;
    public final void rule__Deployment__ReplicasAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2838:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:2839:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:2839:2: ( RULE_INT )
            // InternalKubeArchitect.g:2840:3: RULE_INT
            {
             before(grammarAccess.getDeploymentAccess().getReplicasINTTerminalRuleCall_4_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getDeploymentAccess().getReplicasINTTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__ReplicasAssignment_4_1"


    // $ANTLR start "rule__Deployment__ContainersAssignment_5"
    // InternalKubeArchitect.g:2849:1: rule__Deployment__ContainersAssignment_5 : ( ruleContainer ) ;
    public final void rule__Deployment__ContainersAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2853:1: ( ( ruleContainer ) )
            // InternalKubeArchitect.g:2854:2: ( ruleContainer )
            {
            // InternalKubeArchitect.g:2854:2: ( ruleContainer )
            // InternalKubeArchitect.g:2855:3: ruleContainer
            {
             before(grammarAccess.getDeploymentAccess().getContainersContainerParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleContainer();

            state._fsp--;

             after(grammarAccess.getDeploymentAccess().getContainersContainerParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__ContainersAssignment_5"


    // $ANTLR start "rule__Deployment__ServiceAssignment_6"
    // InternalKubeArchitect.g:2864:1: rule__Deployment__ServiceAssignment_6 : ( ruleService ) ;
    public final void rule__Deployment__ServiceAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2868:1: ( ( ruleService ) )
            // InternalKubeArchitect.g:2869:2: ( ruleService )
            {
            // InternalKubeArchitect.g:2869:2: ( ruleService )
            // InternalKubeArchitect.g:2870:3: ruleService
            {
             before(grammarAccess.getDeploymentAccess().getServiceServiceParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleService();

            state._fsp--;

             after(grammarAccess.getDeploymentAccess().getServiceServiceParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__ServiceAssignment_6"


    // $ANTLR start "rule__Deployment__SecretRefsAssignment_7"
    // InternalKubeArchitect.g:2879:1: rule__Deployment__SecretRefsAssignment_7 : ( ruleSecretRef ) ;
    public final void rule__Deployment__SecretRefsAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2883:1: ( ( ruleSecretRef ) )
            // InternalKubeArchitect.g:2884:2: ( ruleSecretRef )
            {
            // InternalKubeArchitect.g:2884:2: ( ruleSecretRef )
            // InternalKubeArchitect.g:2885:3: ruleSecretRef
            {
             before(grammarAccess.getDeploymentAccess().getSecretRefsSecretRefParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleSecretRef();

            state._fsp--;

             after(grammarAccess.getDeploymentAccess().getSecretRefsSecretRefParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__SecretRefsAssignment_7"


    // $ANTLR start "rule__Deployment__ConfigMapRefsAssignment_8"
    // InternalKubeArchitect.g:2894:1: rule__Deployment__ConfigMapRefsAssignment_8 : ( ruleConfigMapRef ) ;
    public final void rule__Deployment__ConfigMapRefsAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2898:1: ( ( ruleConfigMapRef ) )
            // InternalKubeArchitect.g:2899:2: ( ruleConfigMapRef )
            {
            // InternalKubeArchitect.g:2899:2: ( ruleConfigMapRef )
            // InternalKubeArchitect.g:2900:3: ruleConfigMapRef
            {
             before(grammarAccess.getDeploymentAccess().getConfigMapRefsConfigMapRefParserRuleCall_8_0()); 
            pushFollow(FOLLOW_2);
            ruleConfigMapRef();

            state._fsp--;

             after(grammarAccess.getDeploymentAccess().getConfigMapRefsConfigMapRefParserRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Deployment__ConfigMapRefsAssignment_8"


    // $ANTLR start "rule__Stateful__NameAssignment_1"
    // InternalKubeArchitect.g:2909:1: rule__Stateful__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Stateful__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2913:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:2914:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:2914:2: ( RULE_ID )
            // InternalKubeArchitect.g:2915:3: RULE_ID
            {
             before(grammarAccess.getStatefulAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__NameAssignment_1"


    // $ANTLR start "rule__Stateful__ImageAssignment_4"
    // InternalKubeArchitect.g:2924:1: rule__Stateful__ImageAssignment_4 : ( RULE_STRING ) ;
    public final void rule__Stateful__ImageAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2928:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2929:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2929:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2930:3: RULE_STRING
            {
             before(grammarAccess.getStatefulAccess().getImageSTRINGTerminalRuleCall_4_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getImageSTRINGTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__ImageAssignment_4"


    // $ANTLR start "rule__Stateful__StorageAssignment_6"
    // InternalKubeArchitect.g:2939:1: rule__Stateful__StorageAssignment_6 : ( RULE_STRING ) ;
    public final void rule__Stateful__StorageAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2943:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2944:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2944:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2945:3: RULE_STRING
            {
             before(grammarAccess.getStatefulAccess().getStorageSTRINGTerminalRuleCall_6_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStatefulAccess().getStorageSTRINGTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__StorageAssignment_6"


    // $ANTLR start "rule__Stateful__ServiceAssignment_7"
    // InternalKubeArchitect.g:2954:1: rule__Stateful__ServiceAssignment_7 : ( ruleService ) ;
    public final void rule__Stateful__ServiceAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2958:1: ( ( ruleService ) )
            // InternalKubeArchitect.g:2959:2: ( ruleService )
            {
            // InternalKubeArchitect.g:2959:2: ( ruleService )
            // InternalKubeArchitect.g:2960:3: ruleService
            {
             before(grammarAccess.getStatefulAccess().getServiceServiceParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleService();

            state._fsp--;

             after(grammarAccess.getStatefulAccess().getServiceServiceParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Stateful__ServiceAssignment_7"


    // $ANTLR start "rule__Container__NameAssignment_1"
    // InternalKubeArchitect.g:2969:1: rule__Container__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Container__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2973:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:2974:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:2974:2: ( RULE_ID )
            // InternalKubeArchitect.g:2975:3: RULE_ID
            {
             before(grammarAccess.getContainerAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__NameAssignment_1"


    // $ANTLR start "rule__Container__ImageAssignment_3"
    // InternalKubeArchitect.g:2984:1: rule__Container__ImageAssignment_3 : ( RULE_STRING ) ;
    public final void rule__Container__ImageAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:2988:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:2989:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:2989:2: ( RULE_STRING )
            // InternalKubeArchitect.g:2990:3: RULE_STRING
            {
             before(grammarAccess.getContainerAccess().getImageSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getImageSTRINGTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__ImageAssignment_3"


    // $ANTLR start "rule__Container__PortAssignment_4_1"
    // InternalKubeArchitect.g:2999:1: rule__Container__PortAssignment_4_1 : ( RULE_INT ) ;
    public final void rule__Container__PortAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3003:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:3004:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:3004:2: ( RULE_INT )
            // InternalKubeArchitect.g:3005:3: RULE_INT
            {
             before(grammarAccess.getContainerAccess().getPortINTTerminalRuleCall_4_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getContainerAccess().getPortINTTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__PortAssignment_4_1"


    // $ANTLR start "rule__Container__ResourcesAssignment_5"
    // InternalKubeArchitect.g:3014:1: rule__Container__ResourcesAssignment_5 : ( ruleResources ) ;
    public final void rule__Container__ResourcesAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3018:1: ( ( ruleResources ) )
            // InternalKubeArchitect.g:3019:2: ( ruleResources )
            {
            // InternalKubeArchitect.g:3019:2: ( ruleResources )
            // InternalKubeArchitect.g:3020:3: ruleResources
            {
             before(grammarAccess.getContainerAccess().getResourcesResourcesParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleResources();

            state._fsp--;

             after(grammarAccess.getContainerAccess().getResourcesResourcesParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Container__ResourcesAssignment_5"


    // $ANTLR start "rule__Service__TypeAssignment_2"
    // InternalKubeArchitect.g:3029:1: rule__Service__TypeAssignment_2 : ( ruleServiceType ) ;
    public final void rule__Service__TypeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3033:1: ( ( ruleServiceType ) )
            // InternalKubeArchitect.g:3034:2: ( ruleServiceType )
            {
            // InternalKubeArchitect.g:3034:2: ( ruleServiceType )
            // InternalKubeArchitect.g:3035:3: ruleServiceType
            {
             before(grammarAccess.getServiceAccess().getTypeServiceTypeEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleServiceType();

            state._fsp--;

             after(grammarAccess.getServiceAccess().getTypeServiceTypeEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__TypeAssignment_2"


    // $ANTLR start "rule__Service__PortAssignment_3_1"
    // InternalKubeArchitect.g:3044:1: rule__Service__PortAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__Service__PortAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3048:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:3049:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:3049:2: ( RULE_INT )
            // InternalKubeArchitect.g:3050:3: RULE_INT
            {
             before(grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_3_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getServiceAccess().getPortINTTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Service__PortAssignment_3_1"


    // $ANTLR start "rule__Resources__CpuAssignment_2_1"
    // InternalKubeArchitect.g:3059:1: rule__Resources__CpuAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__Resources__CpuAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3063:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:3064:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:3064:2: ( RULE_STRING )
            // InternalKubeArchitect.g:3065:3: RULE_STRING
            {
             before(grammarAccess.getResourcesAccess().getCpuSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getCpuSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__CpuAssignment_2_1"


    // $ANTLR start "rule__Resources__MemAssignment_3_1"
    // InternalKubeArchitect.g:3074:1: rule__Resources__MemAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__Resources__MemAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3078:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:3079:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:3079:2: ( RULE_STRING )
            // InternalKubeArchitect.g:3080:3: RULE_STRING
            {
             before(grammarAccess.getResourcesAccess().getMemSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getResourcesAccess().getMemSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Resources__MemAssignment_3_1"


    // $ANTLR start "rule__Autoscaler__MinAssignment_2"
    // InternalKubeArchitect.g:3089:1: rule__Autoscaler__MinAssignment_2 : ( RULE_INT ) ;
    public final void rule__Autoscaler__MinAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3093:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:3094:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:3094:2: ( RULE_INT )
            // InternalKubeArchitect.g:3095:3: RULE_INT
            {
             before(grammarAccess.getAutoscalerAccess().getMinINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getMinINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__MinAssignment_2"


    // $ANTLR start "rule__Autoscaler__MaxAssignment_4"
    // InternalKubeArchitect.g:3104:1: rule__Autoscaler__MaxAssignment_4 : ( RULE_INT ) ;
    public final void rule__Autoscaler__MaxAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3108:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:3109:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:3109:2: ( RULE_INT )
            // InternalKubeArchitect.g:3110:3: RULE_INT
            {
             before(grammarAccess.getAutoscalerAccess().getMaxINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getMaxINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__MaxAssignment_4"


    // $ANTLR start "rule__Autoscaler__CpuPercentAssignment_6"
    // InternalKubeArchitect.g:3119:1: rule__Autoscaler__CpuPercentAssignment_6 : ( RULE_INT ) ;
    public final void rule__Autoscaler__CpuPercentAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3123:1: ( ( RULE_INT ) )
            // InternalKubeArchitect.g:3124:2: ( RULE_INT )
            {
            // InternalKubeArchitect.g:3124:2: ( RULE_INT )
            // InternalKubeArchitect.g:3125:3: RULE_INT
            {
             before(grammarAccess.getAutoscalerAccess().getCpuPercentINTTerminalRuleCall_6_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getAutoscalerAccess().getCpuPercentINTTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Autoscaler__CpuPercentAssignment_6"


    // $ANTLR start "rule__Ingress__HostAssignment_2"
    // InternalKubeArchitect.g:3134:1: rule__Ingress__HostAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Ingress__HostAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3138:1: ( ( RULE_STRING ) )
            // InternalKubeArchitect.g:3139:2: ( RULE_STRING )
            {
            // InternalKubeArchitect.g:3139:2: ( RULE_STRING )
            // InternalKubeArchitect.g:3140:3: RULE_STRING
            {
             before(grammarAccess.getIngressAccess().getHostSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getIngressAccess().getHostSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__HostAssignment_2"


    // $ANTLR start "rule__Ingress__TlsAssignment_3_1"
    // InternalKubeArchitect.g:3149:1: rule__Ingress__TlsAssignment_3_1 : ( RULE_BOOLEAN ) ;
    public final void rule__Ingress__TlsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3153:1: ( ( RULE_BOOLEAN ) )
            // InternalKubeArchitect.g:3154:2: ( RULE_BOOLEAN )
            {
            // InternalKubeArchitect.g:3154:2: ( RULE_BOOLEAN )
            // InternalKubeArchitect.g:3155:3: RULE_BOOLEAN
            {
             before(grammarAccess.getIngressAccess().getTlsBOOLEANTerminalRuleCall_3_1_0()); 
            match(input,RULE_BOOLEAN,FOLLOW_2); 
             after(grammarAccess.getIngressAccess().getTlsBOOLEANTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Ingress__TlsAssignment_3_1"


    // $ANTLR start "rule__SecretRef__NameAssignment_1"
    // InternalKubeArchitect.g:3164:1: rule__SecretRef__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__SecretRef__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3168:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:3169:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:3169:2: ( RULE_ID )
            // InternalKubeArchitect.g:3170:3: RULE_ID
            {
             before(grammarAccess.getSecretRefAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__NameAssignment_1"


    // $ANTLR start "rule__SecretRef__SecretNameAssignment_3"
    // InternalKubeArchitect.g:3179:1: rule__SecretRef__SecretNameAssignment_3 : ( RULE_ID ) ;
    public final void rule__SecretRef__SecretNameAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3183:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:3184:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:3184:2: ( RULE_ID )
            // InternalKubeArchitect.g:3185:3: RULE_ID
            {
             before(grammarAccess.getSecretRefAccess().getSecretNameIDTerminalRuleCall_3_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getSecretNameIDTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__SecretNameAssignment_3"


    // $ANTLR start "rule__SecretRef__KeyAssignment_5"
    // InternalKubeArchitect.g:3194:1: rule__SecretRef__KeyAssignment_5 : ( RULE_ID ) ;
    public final void rule__SecretRef__KeyAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3198:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:3199:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:3199:2: ( RULE_ID )
            // InternalKubeArchitect.g:3200:3: RULE_ID
            {
             before(grammarAccess.getSecretRefAccess().getKeyIDTerminalRuleCall_5_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSecretRefAccess().getKeyIDTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SecretRef__KeyAssignment_5"


    // $ANTLR start "rule__ConfigMapRef__NameAssignment_1"
    // InternalKubeArchitect.g:3209:1: rule__ConfigMapRef__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__ConfigMapRef__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3213:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:3214:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:3214:2: ( RULE_ID )
            // InternalKubeArchitect.g:3215:3: RULE_ID
            {
             before(grammarAccess.getConfigMapRefAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConfigMapRefAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__NameAssignment_1"


    // $ANTLR start "rule__ConfigMapRef__ConfigNameAssignment_3"
    // InternalKubeArchitect.g:3224:1: rule__ConfigMapRef__ConfigNameAssignment_3 : ( RULE_ID ) ;
    public final void rule__ConfigMapRef__ConfigNameAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalKubeArchitect.g:3228:1: ( ( RULE_ID ) )
            // InternalKubeArchitect.g:3229:2: ( RULE_ID )
            {
            // InternalKubeArchitect.g:3229:2: ( RULE_ID )
            // InternalKubeArchitect.g:3230:3: RULE_ID
            {
             before(grammarAccess.getConfigMapRefAccess().getConfigNameIDTerminalRuleCall_3_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConfigMapRefAccess().getConfigNameIDTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConfigMapRef__ConfigNameAssignment_3"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000008002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000940020L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000040002L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000001100020000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000940022L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000002600000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000048008020000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000002600002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000008000000002L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000040000000002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008020000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000024000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000007000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x00000000C0020000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000000000080L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000080000000000L});

}