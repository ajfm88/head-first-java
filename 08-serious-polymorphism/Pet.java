// You say “interface” instead of “class” here.
public interface Pet {
  public abstract void beFriendly();
  // All interface methods are abstract,
  // so they MUST end in semicolons.
  // Remember, they have no body!
  public abstract void play();
}

/*Interface methods are implicitly public and
abstract, so typing in “public” and “abstract”
is optional (in fact, it’s not considered “good
style” to type the words in, but we did here just
to reinforce it).*/