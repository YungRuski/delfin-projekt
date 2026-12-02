import org.junit.jupiter.api.Test;

import javax.xml.transform.Result;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ClubTest {

  @Test
  public void testClubStartsWithNoMembers() {
    //Arrange
    Club club = new Club();

    //Assert
    assertTrue(club.getMembers().isEmpty());
  }

  @Test
  public void testAddMember() {
    //Arrange
    Club club = new Club();
    Member member = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);

    //Act
    club.addMember(member);

    //Assert
    assertEquals(1, club.getMembers().size());
    assertEquals(member, club.getMembers().get(0));
  }

  @Test
  public void testAddMemberWrong() {
    // Arrange
    Club club = new Club();
    Member member = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    // Act
    club.addMember(member);
    boolean result = club.addMember(member);
    // Assert
    assertFalse(result);
  }

  @Test
  public void testAddMoreMembers() {
    //Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);
    Member member3 = new Member(1123, "Tom", LocalDate.of(1999, 9, 17), true);

    //Act
    club.addMember(member1);
    club.addMember(member2);
    club.addMember(member3);

    //Assert
    assertEquals(3, club.getMembers().size());
  }

  @Test
  public void testRemoveMember() {
    // Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);
    Member member3 = new Member(1123, "Tom", LocalDate.of(1999, 9, 17), true);
    // Act
    club.addMember(member1);
    club.addMember(member2);
    club.addMember(member3);

    boolean result = club.removeMember(44444);

    // Assert
    assertFalse(result);
  }

  @Test
  public void testRemoveExistingMember() {
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);
    Member member3 = new Member(1123, "Tom", LocalDate.of(1999, 9, 17), true);
    // Act
    club.addMember(member1);
    club.addMember(member2);
    club.addMember(member3);

    boolean result = club.removeMember(1223);

    // Assert
    assertTrue(result);
    assertFalse(club.getMembers().contains(member2));
  }

  @Test
  public void testCalculatedExpectedFeeEmpty() {
    //Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);
    Member member3 = new Member(1123, "Tom", LocalDate.of(1999, 9, 17), true);
    // Act
    club.addMember(member1);
    club.addMember(member2);
    club.addMember(member3);

    //Assert
    assertEquals(3800, club.calculateExpectedFee());
  }

  @Test
  public void testMemberArrearsWhenEveryonePaid() {
    //Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);

    //Act
    member1.setPaid(true);
    member2.setPaid(true);
    club.addMember(member1);
    club.addMember(member2);

    //Assert
    assertTrue(club.getUnpaidMembers().isEmpty());
  }

  @Test
  public void testMemberArrearsWhenNotEveryoneHasPaid() {
    //Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), false);

    //Act
    member1.setPaid(true);
    member2.setPaid(false);
    club.addMember(member1);
    club.addMember(member2);

    //Assert
    assertFalse(club.getUnpaidMembers().isEmpty());
  }

  @Test
  public void testMemberWhenNoOnePaid() {
    //Arrange
    Club club = new Club();
    Member member1 = new Member(1323, "Per", LocalDate.of(2010, 2, 25), true);
    Member member2 = new Member(1223, "Jan", LocalDate.of(1960, 6, 4), true);

    //Act
    member1.setPaid(false);
    member2.setPaid(false);
    club.addMember(member1);
    club.addMember(member2);

    //Assert
    assertTrue(club.getUnpaidMembers().contains(member1));
    assertTrue(club.getUnpaidMembers().contains(member2));

  }

  @Test
  public void testMember18YearsIsNotJunior() {
    //Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1323, "Per", LocalDate.of(2002, 2, 25));

    //Act
    club.addMember(member1);

    //Assert
    assertFalse(club.getJuniorTeam().contains(member1));
  }

  @Test
  public void testMemberUnder18YearsIsNotSenior() {
    //Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1323, "Per", LocalDate.of(2010, 2, 25));

    //Act
    club.addMember(member1);

    //Assert
    assertFalse(club.getSeniorTeam().contains(member1));
  }

  @Test
  public void testIfMemberIsSenior() {
    //Arrange
    Club club = new Club();
    MemberCompetitive member3 = new MemberCompetitive(1123, "Tom", LocalDate.of(1999, 9, 17));

    //Act
    club.addMember(member3);

    //Assert
    assertTrue(club.getSeniorTeam().contains(member3));
  }

  @Test
  public void testIfMemberIsJunior() {
    //Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1323, "Per", LocalDate.of(2010, 2, 25));

    //Act
    club.addMember(member1);

    //Assert
    assertTrue(club.getJuniorTeam().contains(member1));
  }

  @Test
  public void testAddMultipleCompetitiveMembers() {
    //Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "Per", LocalDate.of(2010, 2, 25));
    MemberCompetitive member2 = new MemberCompetitive(2, "Jan", LocalDate.of(2000, 6, 4));

    //Act
    club.addMember(member1);
    club.addMember(member2);

    //Assert
    assertEquals(2, club.getMemberCompetitive().size());
  }

  @Test
  public void testFindCompetitiveMember() {
    // Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "Per", LocalDate.of(2010, 2, 25));
    MemberCompetitive member2 = new MemberCompetitive(2, "Jan", LocalDate.of(2000, 6, 4));
    club.addMember(member1);
    club.addMember(member2);
    // Act
    MemberCompetitive result = club.findCompetitiveMember(2);
    // Assert
    assertEquals(member2, result);
  }

  @Test
  public void testFindCompetitivMemberNotFound(){
    // Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "per", LocalDate.of(2010, 2, 25));
    club.addMember(member1);
    // Act
    MemberCompetitive result = club.findCompetitiveMember(33333);
    // Assert
    assertNull(result);
  }

  @Test
  public void testFindMember(){
    // Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "Per", LocalDate.of(2010, 2, 25));
    MemberCompetitive member2 = new MemberCompetitive(2, "Jan", LocalDate.of(2000, 6, 4));
    club.addMember(member1);
    club.addMember(member2);
    // Act
    Member result = club.findMember(2);
    // Assert
    assertEquals(member2, result);
  }

  @Test
  public void testFindMemberNotFound(){
    // Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "Per", LocalDate.of(2010, 2, 25));
    club.addMember(member1);
    // Act
    Member result = club.findMember(55555);
    // Assert
    assertNull(result);
  }

  @Test
  public void testGetPaidMembers() {
    // Arrange
    Club club = new Club();
    MemberCompetitive member1 = new MemberCompetitive(1, "Per", LocalDate.of(2010, 2, 25));
    MemberCompetitive member2 = new MemberCompetitive(2, "Jan", LocalDate.of(2000, 6, 4));
    club.addMember(member1);
    club.addMember(member2);
    member1.setPaid(true);
    member2.setPaid(false);
    // Act
    List<Member> paid = club.getPaidMembers();
    // Assert
    assertTrue(paid.contains(member1));
    assertFalse(paid.contains(member2));
  }
}
