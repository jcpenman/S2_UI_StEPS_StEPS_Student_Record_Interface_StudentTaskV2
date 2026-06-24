package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.IgetTaskTypes_PortType.getTaskTypes.
 */
@ManagedBean(name = "GetTaskTypes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetTaskTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8840175976008603648L;

	/**
	 * Default constructor
	 */
	public GetTaskTypes_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.IgetTaskTypes_PortType.class, // port type proxy class
			"getTaskTypes", // method to invoke
			new String[] { "getAppTypes", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskTypes.wsdl");
		setMapUrls(new String[] { "classpath:getTaskTypes.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5985506316697596928L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getAppTypes  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getGetAppTypes() {
			return getAppTypes;
		}

		public void setGetAppTypes(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypes getAppTypes) {
			this.getAppTypes = getAppTypes;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.getAppTypesResponse)result;
	}
	

		
}