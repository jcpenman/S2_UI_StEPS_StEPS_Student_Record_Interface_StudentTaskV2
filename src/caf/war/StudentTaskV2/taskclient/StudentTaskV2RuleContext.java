package caf.war.StudentTaskV2.taskclient;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2RuleContext")
@SessionScoped
@DTManagedBean(displayName = "Student Task V2 Rule Context", beanType = BeanType.DEFAULT)
public class StudentTaskV2RuleContext  extends  com.webmethods.caf.faces.data.task.impl.BaseTaskRuleContext {

	private transient caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.GetLastAcceptedByForSRN getLastAcceptedByForSRN = null;
	private static final String[][] GETLASTACCEPTEDBYFORSRN_PROPERTY_BINDINGS = new String[][] {
		{"#{getLastAcceptedByForSRN.authCredentials.authenticationMethod}", "1"},
		{"#{getLastAcceptedByForSRN.authCredentials.requiresAuth}", "true"},
		{"#{getLastAcceptedByForSRN.autoRefresh}", "true"},
		{"#{getLastAcceptedByForSRN.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_AutoTaskAllocation.flow:getLastAcceptedByForSRN_WSD"},
		{"#{getLastAcceptedByForSRN.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLastAcceptedByForSRN.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLastAcceptedByForSRN.parameters.getLastAcceptedByForSRNInput.getLastAcceptedByForSRNInput.srn}", "#{currentTask.taskData.student_Data.studRefNum}"},
		{"#{getLastAcceptedByForSRN.parameters.getLastAcceptedByForSRNInput.getLastAcceptedByForSRNInput.sessionCode}", "#{currentTask.taskData.student_Data.sessionCode}"},
		{"#{getLastAcceptedByForSRN.parameters.getLastAcceptedByForSRNInput.getLastAcceptedByForSRNInput.workQueue}", "#{currentTask.taskData.task_Data.workQueue}"},
		{"#{getLastAcceptedByForSRN.parameters.getLastAcceptedByForSRNInput.getLastAcceptedByForSRNInput.processName}", "#{currentTask.taskInfo.name}"},
		{"#{getLastAcceptedByForSRN.parameters.getLastAcceptedByForSRNInput.getLastAcceptedByForSRNInput.taskType}", "#{currentTask.taskData.task_Data.taskType}"},
	};
	public caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.GetLastAcceptedByForSRN getGetLastAcceptedByForSRN()  {
		if (getLastAcceptedByForSRN == null) {
		    getLastAcceptedByForSRN = (caf.war.StudentTaskV2.wsclient.steps_autotaskallocation.flow.getlastacceptedbyforsrn_wsd.GetLastAcceptedByForSRN)resolveExpression("#{GetLastAcceptedByForSRN}");
		}
	
	    resolveDataBinding(GETLASTACCEPTEDBYFORSRN_PROPERTY_BINDINGS, getLastAcceptedByForSRN, "getLastAcceptedByForSRN", false, false);
		return getLastAcceptedByForSRN;
	}

}