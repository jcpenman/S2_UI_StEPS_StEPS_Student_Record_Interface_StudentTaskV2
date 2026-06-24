package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.IgetTaskTypeCategories_WSD_PortType.getTaskTypeCategories.
 */
@ManagedBean(name = "GetTaskTypeCategories")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetTaskTypeCategories_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7555993188207179776L;

	/**
	 * Default constructor
	 */
	public GetTaskTypeCategories_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.IgetTaskTypeCategories_WSD_PortType.class, // port type proxy class
			"getTaskTypeCategories", // method to invoke
			new String[] { "getCategoriesByTaskType", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskTypeCategories_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTaskTypeCategories_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3615254783234394112L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getCategoriesByTaskType  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getGetCategoriesByTaskType() {
			return getCategoriesByTaskType;
		}

		public void setGetCategoriesByTaskType(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskType getCategoriesByTaskType) {
			this.getCategoriesByTaskType = getCategoriesByTaskType;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.getCategoriesByTaskTypeResponse)result;
	}
	

		
}