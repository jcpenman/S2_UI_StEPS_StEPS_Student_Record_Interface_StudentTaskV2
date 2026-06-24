package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IisApplicationNew_WSD_PortType.isApplicationNew.
 */
@ManagedBean(name = "IsApplicationNew")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IsApplicationNew_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 150982816893835264L;

	/**
	 * Default constructor
	 */
	public IsApplicationNew_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IisApplicationNew_WSD_PortType.class, // port type proxy class
			"isApplicationNew", // method to invoke
			new String[] { "isApplicationNew", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isApplicationNew_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isApplicationNew_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7749681196924361728L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew isApplicationNew  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew getIsApplicationNew() {
			return isApplicationNew;
		}

		public void setIsApplicationNew(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNew isApplicationNew) {
			this.isApplicationNew = isApplicationNew;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.isApplicationNewResponse)result;
	}
	

		
}