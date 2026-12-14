package atlas.hashing;
import org.junit.jupiter.api.Test;
class RollingHashTest {
    @Test void fingerprintsWindowsAndExactRanges() { RollingHashCoreChecks.run(); }
    @Test void judgeContractsAndForcedCollisions() { atlas.hashing.adapters.rolling.RollingHashPracticeChecks.run(); }
}
