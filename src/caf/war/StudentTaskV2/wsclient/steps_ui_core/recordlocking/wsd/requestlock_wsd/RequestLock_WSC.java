package caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.IrequestLock_WSD_PortType.requestLock.
 */
@ManagedBean(name = "RequestLock")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class RequestLock_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 283150469033541632L;

	/**
	 * Default constructor
	 */
	public RequestLock_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.IrequestLock_WSD_PortType.class, // port type proxy class
			"requestLock", // method to invoke
			new String[] { "requestLock", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:requestLock_WSD.wsdl");
		setMapUrls(new String[] { "classpath:requestLock_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8783094319101792256L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock requestLock  = new  caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock getRequestLock() {
			return requestLock;
		}

		public void setRequestLock(caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLock requestLock) {
			this.requestLock = requestLock;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.requestLockResponse)result;
	}
	

		
}