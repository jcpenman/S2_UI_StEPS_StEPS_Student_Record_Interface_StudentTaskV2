package caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.IgetQACount_WSD_PortType.getQACount.
 */
@ManagedBean(name = "GetQACount")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetQACount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3047152485331717120L;

	/**
	 * Default constructor
	 */
	public GetQACount_WSC() {
		super(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.IgetQACount_WSD_PortType.class, // port type proxy class
			"getQACount", // method to invoke
			new String[] { "getQACount", }, // method parameter names
			new Class[] { caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getQACount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getQACount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5580544648813892608L;

		public Parameters() {
		}
	
		private caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getQACount  = new  caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount() ;

		public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getGetQACount() {
			return getQACount;
		}

		public void setGetQACount(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACount getQACount) {
			this.getQACount = getQACount;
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
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse getResult() {
		return (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.getQACountResponse)result;
	}
	

		
}