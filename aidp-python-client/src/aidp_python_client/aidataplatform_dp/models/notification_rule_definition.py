# coding: utf-8
# Copyright (c) 2026, Oracle and/or its affiliates.  All rights reserved.



from oci.util import formatted_flat_dict, NONE_SENTINEL, value_allowed_none_or_none_sentinel  # noqa: F401
from oci.decorators import init_model_state_from_kwargs


@init_model_state_from_kwargs
class NotificationRuleDefinition(object):
    """
    Notification rule configuration. A match requires
    the rule scope and category, at least one resource selector, and at least one action trigger.
    Selected resources must belong to the rule scope and be accessible to the caller.
    This model stores event matching and optional message customization. Producers evaluate job and system conditions and supply runtime event messages; this model does not define metric thresholds or implement evaluation or delivery scheduling.
    """

    def __init__(self, **kwargs):
        """
        Initializes a new NotificationRuleDefinition object with values from keyword arguments.
        The following keyword arguments are supported (corresponding to the getters/setters of this class):

        :param resource_selectors:
            The value to assign to the resource_selectors property of this NotificationRuleDefinition.
        :type resource_selectors: list[oci.aidataplatform_dp.models.NotificationRuleResourceSelector]

        :param action_triggers:
            The value to assign to the action_triggers property of this NotificationRuleDefinition.
        :type action_triggers: list[oci.aidataplatform_dp.models.NotificationRuleActionTrigger]

        :param message_settings:
            The value to assign to the message_settings property of this NotificationRuleDefinition.
        :type message_settings: oci.aidataplatform_dp.models.NotificationRuleMessageSettings

        :param run_duration_threshold_minutes:
            The value to assign to the run_duration_threshold_minutes property of this NotificationRuleDefinition.
        :type run_duration_threshold_minutes: int

        """
        self.swagger_types = {
            'resource_selectors': 'list[NotificationRuleResourceSelector]',
            'action_triggers': 'list[NotificationRuleActionTrigger]',
            'message_settings': 'NotificationRuleMessageSettings',
            'run_duration_threshold_minutes': 'int'
        }
        self.attribute_map = {
            'resource_selectors': 'resourceSelectors',
            'action_triggers': 'actionTriggers',
            'message_settings': 'messageSettings',
            'run_duration_threshold_minutes': 'runDurationThresholdMinutes'
        }
        self._resource_selectors = None
        self._action_triggers = None
        self._message_settings = None
        self._run_duration_threshold_minutes = None

    @property
    def resource_selectors(self):
        """
        **[Required]** Gets the resource_selectors of this NotificationRuleDefinition.
        Resources and optional child resources selected by the user.


        :return: The resource_selectors of this NotificationRuleDefinition.
        :rtype: list[oci.aidataplatform_dp.models.NotificationRuleResourceSelector]
        """
        return self._resource_selectors

    @resource_selectors.setter
    def resource_selectors(self, resource_selectors):
        """
        Sets the resource_selectors of this NotificationRuleDefinition.
        Resources and optional child resources selected by the user.


        :param resource_selectors: The resource_selectors of this NotificationRuleDefinition.
        :type: list[oci.aidataplatform_dp.models.NotificationRuleResourceSelector]
        """
        self._resource_selectors = resource_selectors

    @property
    def action_triggers(self):
        """
        **[Required]** Gets the action_triggers of this NotificationRuleDefinition.
        Operations and optional statuses that trigger notification delivery.


        :return: The action_triggers of this NotificationRuleDefinition.
        :rtype: list[oci.aidataplatform_dp.models.NotificationRuleActionTrigger]
        """
        return self._action_triggers

    @action_triggers.setter
    def action_triggers(self, action_triggers):
        """
        Sets the action_triggers of this NotificationRuleDefinition.
        Operations and optional statuses that trigger notification delivery.


        :param action_triggers: The action_triggers of this NotificationRuleDefinition.
        :type: list[oci.aidataplatform_dp.models.NotificationRuleActionTrigger]
        """
        self._action_triggers = action_triggers

    @property
    def message_settings(self):
        """
        Gets the message_settings of this NotificationRuleDefinition.

        :return: The message_settings of this NotificationRuleDefinition.
        :rtype: oci.aidataplatform_dp.models.NotificationRuleMessageSettings
        """
        return self._message_settings

    @message_settings.setter
    def message_settings(self, message_settings):
        """
        Sets the message_settings of this NotificationRuleDefinition.

        :param message_settings: The message_settings of this NotificationRuleDefinition.
        :type: oci.aidataplatform_dp.models.NotificationRuleMessageSettings
        """
        self._message_settings = message_settings

    @property
    def run_duration_threshold_minutes(self):
        """
        Gets the run_duration_threshold_minutes of this NotificationRuleDefinition.
        Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.


        :return: The run_duration_threshold_minutes of this NotificationRuleDefinition.
        :rtype: int
        """
        return self._run_duration_threshold_minutes

    @run_duration_threshold_minutes.setter
    def run_duration_threshold_minutes(self, run_duration_threshold_minutes):
        """
        Sets the run_duration_threshold_minutes of this NotificationRuleDefinition.
        Minimum runtime in minutes for selected workflow job runs; must be at least 15. Omit for event-based rules.


        :param run_duration_threshold_minutes: The run_duration_threshold_minutes of this NotificationRuleDefinition.
        :type: int
        """
        self._run_duration_threshold_minutes = run_duration_threshold_minutes

    def __repr__(self):
        return formatted_flat_dict(self)

    def __eq__(self, other):
        if other is None:
            return False

        return self.__dict__ == other.__dict__

    def __ne__(self, other):
        return not self == other
