package caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd;


import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.getLastAcceptedByForSRN.
 */
@ManagedBean(name = "GetLastAcceptedByForSRN")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLastAcceptedByForSRN extends com.webmethods.caf.faces.data.ws.wss.WSSContentProvider {

	private static final long serialVersionUID = 1839123225712460800L;
	
	/**
	 * Constructor
	 */
	public GetLastAcceptedByForSRN() {
		super(caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.class,  // port type proxy class
			"getLastAcceptedByForSRN", // method to invoke
			new String[] { "getLastAcceptedByForSRNInput", } // method parameter names
		);
		
		// init wsclient
		initParams();
		
		
		// parameters bean
		parameters = new Parameters();
			
		// initial result
		result = null;
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters implements Serializable {

		private static final long serialVersionUID = 4250595358687501312L;
		
		public Parameters() {
		}
	
	  
		private caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNInputE getLastAcceptedByForSRNInput  = new  caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNInputE() ;

		public caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNInputE getGetLastAcceptedByForSRNInput() {
			return getLastAcceptedByForSRNInput;
		}

		public void setGetLastAcceptedByForSRNInput(caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNInputE getLastAcceptedByForSRNInput) {
			this.getLastAcceptedByForSRNInput = getLastAcceptedByForSRNInput;
		}
		
	}
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result bean
	 */
	public caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNOutputE getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.StEPS_AutoTaskAllocationFlowGetLastAcceptedByForSRN_WSDStub.GetLastAcceptedByForSRNOutputE)result;
	}
	
	
}