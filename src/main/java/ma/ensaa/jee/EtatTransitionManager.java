package ma.ensaa.jee;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class EtatTransitionManager {
    private final List<Transition> transitions;
    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = transitions;
    }
    public void verifierTransition(Compte compte) {
        for (Transition transition : transitions) {
            if (transition.from.equals(compte.getEtatName().getClass())
                    && transition.condition.test(compte)) {
                try {
                    EtatCompte nouvelEtat = transition.to.getDeclaredConstructor().newInstance();
                    compte.setEtatName(nouvelEtat);
                    return;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static class Transition{
        private Class<? extends EtatCompte> from;
        private Class<? extends EtatCompte> to;
        private Predicate<Compte> condition;
        public Transition(Class<? extends EtatCompte> from, Class<? extends EtatCompte> to, Predicate<Compte> condition) {
            this.from = from;
            this.to = to;
            this.condition = condition;
        }
    }
    public static class Builder {
        private List<Transition> transitions = new ArrayList<>();
        public Builder addTransition(Class<? extends EtatCompte> from, Class<? extends EtatCompte> to, Predicate<Compte> condition) {
            transitions.add(new Transition(from, to, condition));
            return this;
        }

        public EtatTransitionManager build() {
            return new EtatTransitionManager(transitions);
        }
    }
}
