package com.sreenivas.authz.internal.rule;

import com.sreenivas.authz.internal.common.PermissionEffect;
import com.sreenivas.authz.internal.model.Resource;
import com.sreenivas.authz.internal.model.User;
import com.sreenivas.authz.internal.operation.Operation;

public class RuleFactory extends AbstractRuleFactory<Rule>{
    //TODO: rules will be declated so need a bulk population strategy,
    /// @param resource
    /// @param operation
    /// @param effect
    /// @param ruleContext
    /// @return
    @Override
    public Rule createRule(Resource resource, Operation operation, PermissionEffect effect, User creator, RuleContext ruleContext) {
        return new Rule(resource, operation, effect, creator);
    }
}
